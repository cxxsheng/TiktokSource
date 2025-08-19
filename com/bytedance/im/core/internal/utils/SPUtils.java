package com.bytedance.im.core.internal.utils;

import X.InterfaceC20396214kf;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.dependency.IImSDKMonitor;
import com.bytedance.im.core.dependency.ISP;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.conversation.ConversationSyncModel;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class SPUtils extends MultiInstanceBaseObject implements InterfaceC20396214kf, ISPUtilsExposeAbility {
    public static volatile long f;
    public final ISP a;
    public final DefaultSP b;
    public final ISP c;
    public volatile String d;
    public volatile Boolean e;

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void setHasNormalConversationInDB(boolean z) {
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final int LJJLJLI() {
        return this.a.getInt(f4("im_reset_count"), 0);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final String LJLJI() {
        return this.a.getString(f4("pre_token"), "");
    }

    public final boolean U3() {
        if (!(this.a instanceof DefaultSP) && !(this.c instanceof DefaultSP)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean V() {
        return this.a.getBoolean(f4("test_close_recent_link"), false);
    }

    public final boolean V3() {
        return this.a.getBoolean("opt_filter_sending_msg", false);
    }

    public final boolean W3() {
        return this.a.getBoolean(g4(1, "need_fix_duplicate_conv_member"), true);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final long getBaseMsgIndexV2() {
        return getIMClient().getOptions().recentLinkConfig.baseIndexV2;
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean isAllowPagination() {
        return this.a.getBoolean(f4("allow_conversation_pagination"), false);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean isEverUseRecentLink() {
        return this.a.getBoolean(f4("ever_use_recent_link"), false);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean isMsgTableFlagUpdated() {
        return this.a.getBoolean(f4("msg_flag_bits_updated"), false);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean m1() {
        return this.a.getBoolean(f4("test_close_online_msg"), false);
    }

    public final String n3() {
        return this.a.getString(f4("conversation_fix_error"), "");
    }

    public final String p3() {
        return this.a.getString(f4("conversation_need_fix"), "");
    }

    public final long r3() {
        return this.c.getLong("target_uid", -1L);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean w1() {
        return this.a.getBoolean("msg_db_encrypt_statue", false);
    }

    public static class DefaultSP extends MultiInstanceBaseObject implements ISP {
        public final SharedPreferences a;
        public final HashMap<String, Long> b;

        @Override // com.bytedance.im.core.dependency.ISP
        public final void clearAll() {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().clear().commit();
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final boolean contains(String str) {
            return this.a.contains(str);
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final void remove(String str) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().remove(str).commit();
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final boolean getBoolean(String str, boolean z) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return false;
            }
            return sharedPreferences.getBoolean(str, z);
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final int getInt(String str, int i) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return 0;
            }
            return sharedPreferences.getInt(str, i);
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final long getLong(String str, Long l) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return 0L;
            }
            return sharedPreferences.getLong(str, l.longValue());
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final String getString(String str, String str2) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return null;
            }
            return sharedPreferences.getString(str, str2);
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final byte[] getBytes(String str, byte[] bArr) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return null;
            }
            String string = sharedPreferences.getString(str, null);
            if (string != null) {
                return string.getBytes();
            }
            return bArr;
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final Float getFloat(String str, Float f) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return Float.valueOf(0.0f);
            }
            return Float.valueOf(sharedPreferences.getFloat(str, f.floatValue()));
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final void putBoolean(String str, boolean z) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().putBoolean(str, z).commit();
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final void putBytes(String str, byte[] bArr) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().putString(str, new String(bArr)).commit();
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final void putFloat(String str, Float f) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().putFloat(str, f.floatValue()).commit();
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final void putInt(String str, int i) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().putInt(str, i).commit();
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final void putLong(String str, Long l) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().putLong(str, l.longValue()).commit();
        }

        @Override // com.bytedance.im.core.dependency.ISP
        public final void putString(String str, String str2) {
            SharedPreferences sharedPreferences = this.a;
            if (sharedPreferences == null) {
                return;
            }
            sharedPreferences.edit().putString(str, str2).commit();
        }

        public DefaultSP(IMSdkContext iMSdkContext, String str, boolean z) throws JSONException {
            String strRelease;
            super(iMSdkContext);
            this.b = new HashMap<>();
            Context context = getIMClient().getContext();
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("im_sdk_sp_backup_");
                sb.append(str);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = str;
            }
            if (context != null) {
                this.a = KevaSpAopHook.getSharedPreferences(context, strRelease, 0);
            }
            if (!z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMSDK_SPUtils constructor, spName:");
                sb2.append(str);
                sb2.append(" trace:");
                sb2.append(Log.getStackTraceString(new Exception()));
                logi(StringBuilderCache.release(sb2));
                try {
                    IImSDKMonitor iImSDKMonitorLIZJ = this.imSdkContext.LIZ.LIZJ();
                    if (iImSDKMonitorLIZJ != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("type", "use_default_sp");
                        jSONObject.put("sp_name", str);
                        jSONObject.put("stack", Log.getStackTraceString(new Exception()));
                        iImSDKMonitorLIZJ.monitorTeaEvent("im_sdk_use_default_sp", jSONObject);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.i.co.in.ut.SPUtils$DefaultSP", "monitorUseDefaultSP", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public final long G3() {
        return this.a.getLong(f4("msg_db_migrate_count"), 0L);
    }

    public final long H3() {
        return this.a.getLong(f4("im_sdk_db_op_times"), 0L);
    }

    public final long K3() {
        return this.a.getLong(f4("im_reconstruct_time"), 0L);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final long LJJZZIII() {
        return this.a.getLong(f4("im_reset_time"), 0L);
    }

    public final boolean X3() {
        boolean z = this.a.getBoolean("opt_stranger_sync", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils isStrangerSync:");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        return z;
    }

    public final boolean b4() {
        if (ThreadUtils.LIZIZ()) {
            return a4();
        }
        return getIMDBManager().o3();
    }

    public final void j3() {
        this.a.putLong(f4("im_sdk_db_op_times"), 0L);
    }

    public final long o3() {
        return this.a.getLong(f4("conversation_init_v2_time"), -1L);
    }

    public final long A3() {
        String strG4 = g4(1, "last_check_cmd_integrity_version_v2");
        long j = this.a.getLong(strG4, 0L);
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastCheckCmdIntegrityVersionV2 key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j);
        logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        return j;
    }

    public final Pair<Long, Long> J3() {
        return new Pair<>(Long.valueOf(this.a.getLong(f4("reconstruct_remind_count"), 0L)), Long.valueOf(this.a.getLong(f4("reconstruct_remind_time"), 0L)));
    }

    public final long N3() {
        long j = this.a.getLong("recent_stranger_load_more_version", 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getStrangerLoadMoreVersion:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final long O3() {
        long j = this.a.getLong(d4(b4()), 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getStrangerVersion:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final boolean Z3() {
        String strF4 = f4("unused_unencrypted_db_deleted");
        boolean z = this.a.getBoolean(strF4, false);
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isUnusedUnecryptedDbDeleted key=");
        sb.append(strF4);
        sb.append(", value=");
        sb.append(z);
        logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        return z;
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void setAllowPagination() {
        this.a.putBoolean(f4("allow_conversation_pagination"), true);
        ConversationSyncModel conversationSyncModel = getConversationListModel().o;
        if (conversationSyncModel.g) {
            PreAsyncInfo.Builder builder = new PreAsyncInfo.Builder(conversationSyncModel.getModuleDepend());
            builder.LIZ.LIZ = false;
            builder.LIZIZ("maybeFillUpForSync");
            conversationSyncModel.P2(builder.LIZ());
        }
    }

    public final long z3() {
        String strG4 = g4(1, "last_check_cmd_async_integrity_version");
        long j = this.a.getLong(strG4, 0L);
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getLastCheckCmdIntegrityVersionV2 key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j);
        logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        return j;
    }

    public final boolean a4() {
        String strF4 = f4("split_db_v2");
        boolean z = this.a.getBoolean(strF4, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils isUseSplitDb splitDb key=");
        sb.append(strF4);
        sb.append(", value=");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        if (this.e != null && z != this.e.booleanValue() && TextUtils.equals(this.d, strF4)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMSDK_SPUtils isUseSplitDb diff key=+");
            sb2.append(strF4);
            sb2.append(", pre=");
            sb2.append(this.e);
            sb2.append(", cur=");
            sb2.append(z);
            loge(StringBuilderCache.release(sb2));
            IMPerfMonitor iMPerfMonitor = getIMPerfMonitor();
            boolean zBooleanValue = this.e.booleanValue();
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMPerfMonitor.imSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_split_state_diff";
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(zBooleanValue), "pre_state");
            teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "cur_state");
            teaEventMonitorBuilder.LJFF();
            this.e = Boolean.valueOf(z);
            return z;
        }
        this.e = Boolean.valueOf(z);
        this.d = strF4;
        return z;
    }

    public final void k4() {
        logi("IMSDK_SPUtils resetWithConfigTime");
        int iLJJLJLI = LJJLJLI();
        Pair<Long, Long> pairJ3 = J3();
        long j = this.a.getLong(f4("last_db_open_error_time"), 0L);
        long j2 = this.a.getLong(f4("last_db_op_error_time"), 0L);
        i3(null);
        this.a.putLong(f4("im_reconstruct_time"), Long.valueOf(System.currentTimeMillis()));
        this.a.putBoolean(f4("reconstruct"), true);
        ISP isp = this.a;
        if (isp != null) {
            isp.putBoolean(f4("init_from_reconstruct"), true);
        }
        this.a.putLong(f4("im_reset_time"), Long.valueOf(SystemClock.uptimeMillis()));
        this.a.putInt(f4("im_reset_count"), iLJJLJLI + 1);
        N4(pairJ3);
        this.a.putLong(f4("last_db_open_error_time"), Long.valueOf(j));
        this.a.putLong(f4("im_reset_count"), Long.valueOf(j2));
    }

    public final void L4(boolean z) {
        this.a.putBoolean(g4(1, "need_fix_duplicate_conv_member"), z);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void LLIIIL(String str) {
        this.a.putString(f4("pre_token"), str);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void r1(boolean z) {
        this.a.putBoolean(f4("test_close_recent_link"), z);
    }

    public final void remove(String str) {
        this.a.remove(f4(str));
    }

    public final void s4(boolean z) {
        this.a.putBoolean(f4("continue_repair"), z);
    }

    @Override // X.InterfaceC20396214kf, com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void setConCoreInfoCreatorUpdated(boolean z) {
        this.a.putBoolean(f4("con_core_info_creator_updated"), z);
    }

    public final void y4(long j) {
        this.a.putLong(f4("fold_box_delete_time"), Long.valueOf(j));
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void z1(boolean z) {
        this.a.putBoolean(f4("test_close_online_msg"), z);
    }

    public static String d4(boolean z) {
        String str;
        if (z) {
            str = "_split_v2";
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recent_stranger_version");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final long C3(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mark_not_display_order_index_");
        sb.append(str);
        return isp.getLong(StringBuilderCache.release(sb), 0L);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final synchronized void LJZ(long j) {
        this.a.putLong(f4(e4(0, "delete_audit_create_time")), Long.valueOf(j));
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean LLLLLLJ(Boolean bool) {
        if (bool == null) {
            return this.a.getBoolean("has_clean_disk_cache", false);
        }
        this.a.putBoolean("has_clean_disk_cache", bool.booleanValue());
        return false;
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final synchronized void LLLLZ(String str) {
        this.a.putString(e4(0, "last_conversation_apply"), str);
    }

    public final void N4(Pair<Long, Long> pair) {
        this.a.putLong(f4("reconstruct_remind_count"), (Long) pair.first);
        this.a.putLong(f4("reconstruct_remind_time"), (Long) pair.second);
    }

    public final void T4(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils  setUnreadOptVersion: ");
        sb.append(i);
        logi(StringBuilderCache.release(sb));
        this.a.putInt(f4("unread_opt_version"), i);
    }

    public final String f4(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getUid());
        sb.append("_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final boolean isConSortOrderUpdated(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stock_sort_order_updated_");
        sb.append(str);
        return isp.getBoolean(f4(StringBuilderCache.release(sb)), false);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void k(long j) {
        if (j >= 0) {
            this.c.putLong("online_msg_delay_time", Long.valueOf(j));
        }
    }

    public final void r4(Pair<Long, Long> pair) {
        this.a.putLong(f4("continue_reconstruct_remind_count"), (Long) pair.first);
        this.a.putLong(f4("continue_reconstruct_remind_time"), (Long) pair.second);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final void setConSortOrderUpdated(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stock_sort_order_updated_");
        sb.append(str);
        isp.putBoolean(f4(StringBuilderCache.release(sb)), true);
    }

    public final long t3(int i) {
        return this.a.getLong(u3(i), -1L);
    }

    public final long B3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("local_visible_min_order_index_");
        sb.append(str);
        return this.a.getLong(g4(1, StringBuilderCache.release(sb)), -1L);
    }

    public final long D3(int i) {
        String strG4 = g4(i, "read_version");
        long j = this.a.getLong(strG4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getMarkReadVersion key:");
        sb.append(strG4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final boolean E3(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("migrate_");
        sb.append(str);
        boolean z = isp.getBoolean(StringBuilderCache.release(sb), false);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils getRunOnce key: ");
        sb2.append(str);
        sb2.append(", value: ");
        sb2.append(z);
        logi(StringBuilderCache.release(sb2));
        return z;
    }

    public final void E4(long j) {
        String strG4 = g4(1, "last_check_cmd_async_integrity_version");
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLastCheckCmdIntegrityVersionV2 key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j);
        logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        this.a.putLong(strG4, Long.valueOf(j));
    }

    public final long F3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("min_index");
        long j = this.a.getLong(f4(StringBuilderCache.release(sb)), 0L);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils getMinIndex: ");
        sb2.append(j);
        logi(StringBuilderCache.release(sb2));
        return j;
    }

    public final void F4(long j) {
        String strG4 = g4(1, "last_check_cmd_integrity_version_v2");
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLastCheckCmdIntegrityVersionV2 key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j);
        logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        this.a.putLong(strG4, Long.valueOf(j));
    }

    public final long I3(boolean z) {
        String strI4 = i4(1, "recent_conv_version", z);
        long j = this.a.getLong(strI4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getRecentVersion key:");
        sb.append(strI4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final long L3(int i) {
        String strG4 = g4(i, "slim_roll_back_recent_conv_version");
        long j = this.a.getLong(strG4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils key:");
        sb.append(strG4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final long LLILLL(Long l) {
        if (l == null) {
            return this.a.getLong(f4("repair_to_restart_app_time"), 0L);
        }
        this.a.putLong(f4("repair_to_restart_app_time"), l);
        return l.longValue();
    }

    public final void O4(String str) {
        String strE4 = e4(0, "key_message_roll_back_info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils key:");
        sb.append(strE4);
        sb.append(", rollbackInfoWrapper :");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        this.a.putString(strE4, str);
    }

    public final void P4(boolean z) {
        String strF4 = f4("split_db_migrate_start_v2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setSplitDbMigrateStart splitDb key=");
        sb.append(strF4);
        sb.append(", value=");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        this.a.putBoolean(strF4, z);
    }

    public final void Q4(boolean z) {
        String strF4 = f4("split_db_migrate_success_v2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setSplitDbMigrateSuccess splitDb key=");
        sb.append(strF4);
        sb.append(", value=");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        this.a.putBoolean(strF4, z);
    }

    public final void R4(long j) {
        if (j < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils SPUtils setStrangerLoadMoreVersion invalid:");
            sb.append(j);
            loge(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils setStrangerLoadMoreVersion:");
        sb2.append(j);
        logi(StringBuilderCache.release(sb2));
        this.a.putLong("recent_stranger_load_more_version", Long.valueOf(j));
    }

    public final boolean S3(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ImSdkConversationExtOpAB.LIZIZ(this.imSdkContext));
        sb.append("_conv_core_ext_migrated_");
        sb.append(str);
        return isp.getBoolean(i4(0, StringBuilderCache.release(sb), b4()), false);
    }

    public final void S4(long j) {
        if (j < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils SPUtils setStrangerVersion invalid:");
            sb.append(j);
            loge(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils setStrangerVersion:");
        sb2.append(j);
        logi(StringBuilderCache.release(sb2));
        this.a.putLong(d4(b4()), Long.valueOf(j));
    }

    public final boolean T3(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ImSdkConversationExtOpAB.LIZIZ(this.imSdkContext));
        sb.append("_conv_settings_ext_migrated_");
        sb.append(str);
        return isp.getBoolean(i4(0, StringBuilderCache.release(sb), b4()), false);
    }

    public final void U4(boolean z) {
        String strF4 = f4("unused_unencrypted_db_deleted");
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUnusedUnencryptedDbDeleted key=");
        sb.append(strF4);
        sb.append(", value=");
        sb.append(z);
        logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
        this.a.putBoolean(strF4, z);
    }

    public final void V4(boolean z) {
        String strF4 = f4("split_db_v2");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setUseSplitDb splitDb key=");
        sb.append(strF4);
        sb.append(", value=");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        this.a.putBoolean(strF4, z);
    }

    public final void c4(int i) {
        String strE4 = e4(i, "user_get_user_v2_ever");
        this.a.putBoolean(strE4, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setGetUserMessageHandlerV2Enable, key:");
        sb.append(strE4);
        sb.append(", enable:");
        sb.append(true);
        logi(StringBuilderCache.release(sb));
    }

    public final synchronized void h3(String str) {
        String strP3 = p3();
        if (!TextUtils.isEmpty(strP3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strP3);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str);
            str = StringBuilderCache.release(sb);
        }
        this.a.putString(f4("conversation_need_fix"), str);
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final long j2(int i) {
        String strG4 = g4(i, "recent_conv_version");
        long j = this.a.getLong(strG4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getRecentVersion key:");
        sb.append(strG4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final long m3(int i) {
        String strG4 = g4(i, "consult_version_new");
        long j = this.a.getLong(strG4, 0L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils key:");
        sb.append(strG4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final synchronized void m4(Set<String> set) {
        String strL4 = l4(p3(), set);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils remain conversation: ");
        sb.append(strL4);
        logi(StringBuilderCache.release(sb));
        this.a.putString(f4("conversation_need_fix"), strL4);
    }

    public final long q3(int i) {
        String strE4 = e4(i, "msg_by_user_cursor");
        long j = this.a.getLong(strE4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils SPUtils getCursor, key:");
        sb.append(strE4);
        sb.append(", cursor:");
        sb.append(j);
        sb.append(", inbox:");
        sb.append(i);
        sb.append(", uid:");
        sb.append(f);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final long s3(Boolean bool) {
        String strF4 = f4("im_sdk_db_open_error_times");
        long j = this.a.getLong(strF4, 0L);
        if (Boolean.TRUE == bool) {
            this.a.putLong(strF4, Long.valueOf(1 + j));
        }
        return j;
    }

    @Override // X.InterfaceC20396214kf
    public final int t(int i) {
        String strE4 = e4(i, "init_v2_page");
        int i2 = this.a.getInt(strE4, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils key:");
        sb.append(strE4);
        sb.append(", initPage:");
        sb.append(i2);
        logi(StringBuilderCache.release(sb));
        return i2;
    }

    public final void t4(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ImSdkConversationExtOpAB.LIZIZ(this.imSdkContext));
        sb.append("_conv_core_ext_migrated_");
        sb.append(str);
        isp.putBoolean(i4(0, StringBuilderCache.release(sb), b4()), true);
    }

    public final String u3(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fts_build_cursor_2_");
        sb.append(i);
        String strG4 = g4(1, StringBuilderCache.release(sb));
        if (getSearchUtils().j3()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strG4);
            sb2.append("_search_opt");
            return StringBuilderCache.release(sb2);
        }
        return strG4;
    }

    public final void u4(String str) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ImSdkConversationExtOpAB.LIZIZ(this.imSdkContext));
        sb.append("_conv_settings_ext_migrated_");
        sb.append(str);
        isp.putBoolean(i4(0, StringBuilderCache.release(sb), b4()), true);
    }

    public final int v3(int i) {
        String strG4 = g4(i, "im_init_v2_status");
        int i2 = this.a.getInt(strG4, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils  getIMInitV2Status: key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(i2);
        logi(StringBuilderCache.release(sb));
        return i2;
    }

    public final long x3(int i) {
        String strG4 = g4(i, "im_thread_init_version");
        long j = this.a.getLong(strG4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getImThreadInitVersion key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final long y3(int i) {
        String strJ4 = j4(i, b4());
        long j = this.a.getLong(strJ4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils getInitV2FailVersion key:");
        sb.append(strJ4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        return j;
    }

    public final boolean Y4(int i) {
        String strE4 = e4(i, "error_consult_conv_version");
        int i2 = this.a.getInt(strE4, 0) + 1;
        if (i2 <= 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils SPUtils shouldIgnoreConsultVersionError, key:");
            sb.append(strE4);
            sb.append(", errorCount:");
            sb.append(i2);
            sb.append(", return forbid");
            logi(StringBuilderCache.release(sb));
            this.a.putInt(strE4, i2);
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils SPUtils shouldIgnoreConsultVersionError, key:");
        sb2.append(strE4);
        sb2.append(", errorCount:");
        sb2.append(i2);
        sb2.append(", return ignore");
        logi(StringBuilderCache.release(sb2));
        this.a.putInt(strE4, 0);
        return true;
    }

    public final boolean Z4(int i) {
        String strE4 = e4(i, "error_conv_version");
        int i2 = this.a.getInt(strE4, 0) + 1;
        if (i2 <= 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils shouldIgnoreError, key:");
            sb.append(strE4);
            sb.append(", errorCount:");
            sb.append(i2);
            sb.append(", return forbid");
            logi(StringBuilderCache.release(sb));
            this.a.putInt(strE4, i2);
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils shouldIgnoreError, key:");
        sb2.append(strE4);
        sb2.append(", errorCount:");
        sb2.append(i2);
        sb2.append(", return ignore");
        logi(StringBuilderCache.release(sb2));
        this.a.putInt(strE4, 0);
        return true;
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final synchronized void addMarkDelGroupErrorConvs(List<String> list) {
        String strRelease;
        if (list.isEmpty()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils addMarkDelGroupErrorConv ");
        sb.append(list);
        logi(StringBuilderCache.release(sb));
        String string = this.a.getString(f4("mark_del_error_conv"), "");
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb2.append(it.next());
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        sb2.deleteCharAt(sb2.length() - 1);
        if (TextUtils.isEmpty(string)) {
            strRelease = sb2.toString();
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(string);
            sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb3.append((Object) sb2);
            strRelease = StringBuilderCache.release(sb3);
        }
        this.a.putString(f4("mark_del_error_conv"), strRelease);
    }

    public final synchronized void g3(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils addConversationFixError ");
        sb.append(str);
        logi(StringBuilderCache.release(sb));
        String strN3 = n3();
        if (!TextUtils.isEmpty(strN3)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strN3);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb2.append(str);
            str = StringBuilderCache.release(sb2);
        }
        this.a.putString(f4("conversation_fix_error"), str);
    }

    public final void i3(String str) {
        logi("IMSDK_SPUtils clear all");
        this.a.clearAll();
        DefaultSP defaultSP = this.b;
        if (defaultSP != null) {
            defaultSP.clearAll();
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "im_sdk_clear_all_sp";
        teaEventMonitorBuilder.LIZ(Log.getStackTraceString(new Exception()), "stack");
        teaEventMonitorBuilder.LIZ("clear_all", "type");
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        teaEventMonitorBuilder.LIZ(str, Scene.SCENE_SERVICE);
        teaEventMonitorBuilder.LIZ(Boolean.TRUE, "use_wcdb2");
        teaEventMonitorBuilder.LJFF();
    }

    public final void o4(long j) {
        long baseMsgIndexV2 = getBaseMsgIndexV2();
        if (j <= baseMsgIndexV2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils  try to set invalid indexV2:");
            sb.append(j);
            sb.append(", local:");
            sb.append(baseMsgIndexV2);
            logw(StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils  update indexV2:");
        sb2.append(j);
        sb2.append(", local:");
        sb2.append(baseMsgIndexV2);
        logi(StringBuilderCache.release(sb2));
        this.a.putLong(f4("base_msg_index_v2"), Long.valueOf(j));
    }

    public final long l3(int i) {
        DefaultSP defaultSP;
        Long lValueOf;
        String strG4 = g4(i, "cmd_index");
        long j = this.a.getLong(strG4, -1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getCmdIndex key:");
        sb.append(strG4);
        sb.append(", index:");
        sb.append(j);
        logi("IMSDK_SPUtils ", StringBuilderCache.release(sb));
        if (j == -1 && (defaultSP = this.b) != null) {
            if (defaultSP.b.containsKey(strG4)) {
                lValueOf = defaultSP.b.get(strG4);
            } else {
                SharedPreferences sharedPreferences = defaultSP.a;
                if (sharedPreferences != null && sharedPreferences.contains(strG4)) {
                    long j2 = defaultSP.a.getLong(strG4, -1L);
                    if (j2 != -1) {
                        defaultSP.b.put(strG4, Long.valueOf(j2));
                        lValueOf = Long.valueOf(j2);
                    }
                }
            }
            if (lValueOf != null) {
                long jLongValue = lValueOf.longValue();
                if (jLongValue != j) {
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "im_sdk_use_default_sp";
                    teaEventMonitorBuilder.LIZ("cmd_index_in_keva_diff_with_sp", "type");
                    teaEventMonitorBuilder.LIZ(strG4, "key");
                    teaEventMonitorBuilder.LIZ(Long.valueOf(j), "keva_value");
                    teaEventMonitorBuilder.LIZ(lValueOf, "sp_value");
                    teaEventMonitorBuilder.LJFF();
                    return jLongValue;
                }
            }
        }
        return j;
    }

    public SPUtils(IMSdkContext context) {
        String strRelease;
        String strRelease2;
        super(context);
        f = getUid();
        boolean zIsMainProcess = getIMClient().getBridge().isMainProcess();
        String prefix = getIMClient().getBridge().getPrefix();
        if (zIsMainProcess) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imsdk_");
            sb.append(getUid());
            strRelease = StringBuilderCache.release(sb);
            if (!TextUtils.isEmpty(prefix)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("imsdk_");
                sb2.append(prefix);
                sb2.append(getUid());
                strRelease = StringBuilderCache.release(sb2);
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("imsdk_sub_");
            sb3.append(getUid());
            strRelease = StringBuilderCache.release(sb3);
            if (!TextUtils.isEmpty(prefix)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("imsdk_sub_");
                sb4.append(prefix);
                sb4.append(getUid());
                strRelease = StringBuilderCache.release(sb4);
            }
        }
        if (getIMClient().getOptions().openMultiAppId) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease);
            sb5.append("_aid");
            sb5.append(getIMClient().getBridge().getAppId());
            strRelease = StringBuilderCache.release(sb5);
        }
        if (getIMClient().getOptions().openMultiAppId) {
            strRelease2 = "imsdk_0";
            if (getIMClient().getOptions().openMultiAppId) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("imsdk_0");
                sb6.append("_aid");
                sb6.append(getIMClient().getBridge().getAppId());
                strRelease2 = StringBuilderCache.release(sb6);
            }
        } else if (getIMClient().getBridge().isMainProcess()) {
            strRelease2 = "imsdk_device_sp";
        } else {
            strRelease2 = "imsdk_sub_device_sp";
        }
        ISP ispKevaSP = getIMClient().getBridge().kevaSP(strRelease);
        if (ispKevaSP != null) {
            this.a = ispKevaSP;
            Intrinsics.checkNotNullParameter(context, "context");
            ABSettingsManager aBSettingsManager = ABSettingsManager.LIZ;
            boolean z = !context.isPigeon();
            aBSettingsManager.getClass();
            if (ABSettingsManager.LIZ(context, "im_sdk_cmd_index_backup_sp", z, true)) {
                this.b = new DefaultSP(context, strRelease, true);
            }
        } else {
            this.a = new DefaultSP(context, strRelease, false);
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("IMSDK_SPUtils init SPUtils the sp is ");
        sb7.append(this.a);
        logi(StringBuilderCache.release(sb7));
        ISP ispKevaSP2 = getIMClient().getBridge().kevaSP(strRelease2);
        this.c = ispKevaSP2;
        if (ispKevaSP2 == null) {
            this.c = new DefaultSP(context, strRelease2, false);
        }
    }

    public final void k3(boolean z) {
        long j;
        long j2;
        long j3;
        long j4;
        String string;
        String string2;
        String string3;
        String string4;
        long j5;
        long j6;
        long j7;
        String string5;
        long j8;
        long j9;
        long j10;
        long j11;
        String strI4 = i4(1, "recent_conv_version", false);
        String strI42 = i4(1, "recent_conv_version", true);
        ISP isp = this.a;
        long j12 = -1;
        if (z) {
            j = -1;
        } else {
            j = isp.getLong(strI4, -1L);
        }
        isp.putLong(strI42, Long.valueOf(j));
        String strI43 = i4(1, "cmd_index", false);
        String strI44 = i4(1, "cmd_index", true);
        if (z) {
            j2 = -1;
        } else {
            j2 = this.a.getLong(strI43, -1L);
        }
        p4(j2, strI44);
        this.a.putLong(strI44, Long.valueOf(j2));
        String strI45 = i4(1, "read_version", false);
        String strI46 = i4(1, "read_version", true);
        ISP isp2 = this.a;
        if (z) {
            j3 = -1;
        } else {
            j3 = isp2.getLong(strI45, -1L);
        }
        isp2.putLong(strI46, Long.valueOf(j3));
        String strJ4 = j4(1, false);
        String strJ42 = j4(1, true);
        ISP isp3 = this.a;
        if (z) {
            j4 = -1;
        } else {
            j4 = isp3.getLong(strJ4, -1L);
        }
        isp3.putLong(strJ42, Long.valueOf(j4));
        String strI47 = i4(1, "recent_conv_range", false);
        String strI48 = i4(1, "recent_conv_range", true);
        ISP isp4 = this.a;
        String string6 = "";
        if (z) {
            string = "";
        } else {
            string = isp4.getString(strI47, "");
        }
        isp4.putString(strI48, string);
        String strI49 = i4(1, "cmd_version_range_store", false);
        String strI410 = i4(1, "cmd_version_range_store", true);
        ISP isp5 = this.a;
        if (z) {
            string2 = "";
        } else {
            string2 = isp5.getString(strI49, "");
        }
        isp5.putString(strI410, string2);
        String strI411 = i4(1, "mark_read_version_range_store", false);
        String strI412 = i4(1, "mark_read_version_range_store", true);
        ISP isp6 = this.a;
        if (z) {
            string3 = "";
        } else {
            string3 = isp6.getString(strI411, "");
        }
        isp6.putString(strI412, string3);
        String strI413 = i4(1, "cmd_executed_version_range_4", false);
        String strI414 = i4(1, "cmd_executed_version_range_4", true);
        ISP isp7 = this.a;
        if (z) {
            string4 = "";
        } else {
            string4 = isp7.getString(strI413, "");
        }
        isp7.putString(strI414, string4);
        String strI415 = i4(1, "last_check_cmd_integrity_version", false);
        String strI416 = i4(1, "last_check_cmd_integrity_version", true);
        ISP isp8 = this.a;
        if (z) {
            j5 = -1;
        } else {
            j5 = isp8.getLong(strI415, -1L);
        }
        isp8.putLong(strI416, Long.valueOf(j5));
        String strI417 = i4(1, "last_check_cmd_integrity_version_v2", false);
        String strI418 = i4(1, "last_check_cmd_integrity_version_v2", true);
        ISP isp9 = this.a;
        if (z) {
            j6 = -1;
        } else {
            j6 = isp9.getLong(strI417, -1L);
        }
        isp9.putLong(strI418, Long.valueOf(j6));
        ISP isp10 = this.a;
        if (z) {
            j7 = -1;
        } else {
            j7 = isp10.getLong(strI417, -1L);
        }
        isp10.putLong(strI418, Long.valueOf(j7));
        String strI419 = i4(1, "im_thread_version_range", false);
        String strI420 = i4(1, "im_thread_version_range", true);
        ISP isp11 = this.a;
        if (z) {
            string5 = "";
        } else {
            string5 = isp11.getString(strI419, "");
        }
        isp11.putString(strI420, string5);
        ISP isp12 = this.a;
        if (z) {
            j8 = -1;
        } else {
            j8 = isp12.getLong(strI419, -1L);
        }
        isp12.putLong(strI420, Long.valueOf(j8));
        String strI421 = i4(1, "im_thread_read_version_range", false);
        String strI422 = i4(1, "im_thread_read_version_range", true);
        ISP isp13 = this.a;
        if (!z) {
            string6 = isp13.getString(strI421, "");
        }
        isp13.putString(strI422, string6);
        String strI423 = i4(2, "consult_version_new", false);
        String strI424 = i4(2, "consult_version_new", true);
        ISP isp14 = this.a;
        long j13 = 0;
        if (z) {
            j9 = 0;
        } else {
            j9 = isp14.getLong(strI423, 0L);
        }
        isp14.putLong(strI424, Long.valueOf(j9));
        String strD4 = d4(false);
        String strD42 = d4(true);
        ISP isp15 = this.a;
        if (!z) {
            j13 = isp15.getLong(strD4, 0L);
        }
        isp15.putLong(strD42, Long.valueOf(j13));
        String strI425 = i4(2, "cmd_message_chain_v2_index", false);
        String strI426 = i4(2, "cmd_message_chain_v2_index", true);
        ISP isp16 = this.a;
        if (z) {
            j10 = -1;
        } else {
            j10 = isp16.getLong(strI425, -1L);
        }
        isp16.putLong(strI426, Long.valueOf(j10));
        String strI427 = i4(2, "recent_cmd_conv_version", false);
        String strI428 = i4(2, "recent_cmd_conv_version", true);
        ISP isp17 = this.a;
        if (z) {
            j11 = -1;
        } else {
            j11 = isp17.getLong(strI427, -1L);
        }
        isp17.putLong(strI428, Long.valueOf(j11));
        String strI429 = i4(2, "cmd_index_backup", false);
        String strI430 = i4(2, "cmd_index_backup", true);
        ISP isp18 = this.a;
        if (!z) {
            j12 = isp18.getLong(strI429, -1L);
        }
        isp18.putLong(strI430, Long.valueOf(j12));
    }

    public final String h4(String str, boolean z) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(e4(1, str));
        if (z) {
            str2 = "_encrypt";
        } else {
            str2 = "";
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final String j4(int i, boolean z) {
        String str;
        if (z) {
            str = "_split_v2";
        } else {
            str = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(e4(i, "init_v2_fail_version"));
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void p4(long j, String str) {
        DefaultSP defaultSP = this.b;
        if (defaultSP != null) {
            defaultSP.b.put(str, Long.valueOf(j));
            SharedPreferences sharedPreferences = defaultSP.a;
            if (sharedPreferences != null) {
                sharedPreferences.edit().putLong(str, j).apply();
            }
        }
    }

    public final long w3(int i, String str) {
        return this.a.getLong(e4(i, str), 0L);
    }

    public final void w4(String str, boolean z) {
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("draft_updated_after_not_display_");
        sb.append(str);
        isp.putBoolean(StringBuilderCache.release(sb), z);
    }

    public final void B4(int i, long j) {
        String strG4 = g4(i, "im_thread_init_version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setImThreadInitVersion key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        this.a.putLong(strG4, Long.valueOf(j));
    }

    public final void C4(int i, int i2) {
        String strE4 = e4(i, "init_v2_page");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils key:");
        sb.append(strE4);
        sb.append(", initPage:");
        sb.append(i2);
        logi(StringBuilderCache.release(sb));
        this.a.putInt(strE4, i2);
    }

    public final void D4(int i, long j) {
        String strJ4 = j4(i, b4());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setInitV2FailVersion key:");
        sb.append(strJ4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        this.a.putLong(strJ4, Long.valueOf(j));
    }

    public final void I4(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setRunOnce key: ");
        sb.append(str);
        sb.append(", value: ");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        ISP isp = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("migrate_");
        sb2.append(str);
        isp.putBoolean(StringBuilderCache.release(sb2), z);
    }

    public final void K4(long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setMinIndexWithOutCheck:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("min_index");
        this.a.putLong(f4(StringBuilderCache.release(sb2)), Long.valueOf(j));
    }

    @Override // X.InterfaceC20396214kf
    public final void LLIZ(int i, long j) {
        String strG4 = g4(i, "cmd_index");
        this.a.putLong(strG4, Long.valueOf(j));
        p4(j, strG4);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils  ");
        sb.append(this.a);
        sb.append(" setCmdIndex key:");
        sb.append(strG4);
        sb.append(", index:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.im.core.internal.utils.ISPUtilsExposeAbility
    public final long a1(Long l, boolean z) {
        if (l == null) {
            ISP isp = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("db_error_repair_duration_");
            sb.append(z);
            return isp.getLong(f4(StringBuilderCache.release(sb)), 0L);
        }
        ISP isp2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("db_error_repair_duration_");
        sb2.append(z);
        isp2.putLong(f4(StringBuilderCache.release(sb2)), l);
        return l.longValue();
    }

    public final String e4(int i, String str) {
        if (i == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getUid());
            sb.append("_");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(getUid());
        sb2.append("_");
        sb2.append(str);
        sb2.append("_");
        sb2.append(i);
        return StringBuilderCache.release(sb2);
    }

    public final String g4(int i, String str) {
        String str2;
        if (getOptions().recentVersionNeedSuffix) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(e4(i, str));
            if (b4()) {
                str2 = "_split_v2";
            } else if (getIMDBHelper().isEncrypt()) {
                str2 = "_encrypt";
            } else {
                str2 = "";
            }
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return e4(i, str);
    }

    public final void z4(int i, int i2) {
        String strG4 = g4(i, "im_init_v2_status");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils  setIMInitV2Status: key=");
        sb.append(strG4);
        sb.append(", value=");
        sb.append(i2);
        logi(StringBuilderCache.release(sb));
        this.a.putInt(strG4, i2);
    }

    public static InterfaceC20396214kf R3(long j, IMSdkContext iMSdkContext) {
        long uid = iMSdkContext.getUid();
        if (j != 0 && uid != j) {
            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(iMSdkContext);
            teaEventMonitorBuilder.LIZ = "im_sdk_error";
            teaEventMonitorBuilder.LIZ("uid_set_error", "type");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("targetUid:");
            sb.append(j);
            sb.append(",curUid:");
            sb.append(uid);
            teaEventMonitorBuilder.LIZ(StringBuilderCache.release(sb), "error_msg");
            teaEventMonitorBuilder.LJFF();
            return new UidNotEqualSpInstance(iMSdkContext);
        }
        return iMSdkContext.LJIJJLI();
    }

    public final void G4(long j, String str) {
        if (getDebugConfigUtils().isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLocalVisibleMinOrderIndex, conversationId:");
            sb.append(str);
            sb.append(", localVisibleMinOrderIndex:");
            sb.append(j);
            loge(StringBuilderCache.release(sb), new Exception("track setLocalVisibleMinOrderIndex"));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("local_visible_min_order_index_");
        sb2.append(str);
        this.a.putLong(g4(1, StringBuilderCache.release(sb2)), Long.valueOf(j));
    }

    public final void H4(int i, long j) {
        String strG4 = g4(i, "read_version");
        this.a.putLong(strG4, Long.valueOf(j));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setMarkReadVersion key:");
        sb.append(strG4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        if (j < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMSDK_SPUtils SPUtils setMarkReadVersion=");
            sb2.append(j);
            logi(StringBuilderCache.release(sb2), new Throwable());
        }
    }

    public final void J4(long j, String str) {
        if (j >= 0 && j > F3(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMSDK_SPUtils setMinIndex:");
            sb.append(j);
            logi(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("min_index");
            this.a.putLong(f4(StringBuilderCache.release(sb2)), Long.valueOf(j));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("IMSDK_SPUtils SPUtils setMinIndex invalid:");
        sb3.append(j);
        loge(StringBuilderCache.release(sb3));
    }

    public final String M3(String str, String str2) {
        String strRelease;
        if (getIMClient().getBridge().isMainProcess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imsdk_");
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("imsdk_sub_");
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        }
        if (getIMClient().getOptions().openMultiAppId || !TextUtils.isEmpty(str)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("_aid");
            sb3.append(str);
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public final void M4(int i, long j) {
        String strG4 = g4(i, "recent_conv_version");
        this.a.putLong(strG4, Long.valueOf(j));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils setRecentVersion key:");
        sb.append(strG4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        if (j < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMSDK_SPUtils SPUtils setRecentVersion=");
            sb2.append(j);
            logi(StringBuilderCache.release(sb2), new Throwable());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> T P3(String str, T t2) {
        if (t2 instanceof Boolean) {
            return (T) Boolean.valueOf(this.a.getBoolean(f4(str), ((Boolean) t2).booleanValue()));
        }
        if (t2 instanceof Integer) {
            return (T) Integer.valueOf(this.a.getInt(f4(str), ((Integer) t2).intValue()));
        }
        if (t2 instanceof Long) {
            return (T) Long.valueOf(this.a.getLong(f4(str), (Long) t2));
        }
        if (t2 instanceof Float) {
            return (T) this.a.getFloat(f4(str), (Float) t2);
        }
        if (t2 instanceof String) {
            return (T) this.a.getString(f4(str), (String) t2);
        }
        throw new RuntimeException("SPUtils getValue type error");
    }

    public final void W4(Object obj, String str) {
        if (obj instanceof Boolean) {
            this.a.putBoolean(f4(str), ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            this.a.putInt(f4(str), ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            this.a.putLong(f4(str), (Long) obj);
        } else if (obj instanceof Float) {
            this.a.putFloat(f4(str), (Float) obj);
        } else {
            if (obj instanceof String) {
                this.a.putString(f4(str), (String) obj);
                return;
            }
            throw new RuntimeException("SPUtils setValue type error");
        }
    }

    public final synchronized String l4(String str, Set<String> set) {
        StringBuilder sb;
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        Collections.addAll(copyOnWriteArraySet, strArrSplit);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            copyOnWriteArraySet.remove(it.next());
        }
        sb = new StringBuilder();
        if (!copyOnWriteArraySet.isEmpty()) {
            Iterator it2 = copyOnWriteArraySet.iterator();
            while (it2.hasNext()) {
                sb.append((String) it2.next());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    public final void n4(String str, String str2) {
        ISP ispKevaSP = getIMClient().getBridge().kevaSP(M3(str, str2));
        if (ispKevaSP == null) {
            ispKevaSP = new DefaultSP(this.imSdkContext, M3(str, str2), false);
        }
        ispKevaSP.clearAll();
        DefaultSP defaultSP = this.b;
        if (defaultSP != null) {
            defaultSP.clearAll();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils  reset uid:");
        sb.append(str2);
        sb.append(" aid: ");
        sb.append(str);
        sb.append(" success!");
        logi(StringBuilderCache.release(sb));
    }

    public final void q4(int i, long j) {
        String strG4 = g4(i, "consult_version_new");
        this.a.putLong(strG4, Long.valueOf(j));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils key:");
        sb.append(strG4);
        sb.append(", version:");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        if (j < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMSDK_SPUtils SPUtils setConsultVersion=");
            sb2.append(j);
            logi(StringBuilderCache.release(sb2), new Throwable());
        }
    }

    public final void v4(int i, long j) {
        String strE4 = e4(i, "msg_by_user_cursor");
        this.a.putLong(strE4, Long.valueOf(j));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMSDK_SPUtils SPUtils setCursor, key:");
        sb.append(strE4);
        sb.append(", cursor:");
        sb.append(j);
        sb.append(", inbox:");
        sb.append(i);
        sb.append(", uid:");
        sb.append(f);
        logi(StringBuilderCache.release(sb));
        if (j < 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("IMSDK_SPUtils SPUtils setCursor=");
            sb2.append(j);
            logi(StringBuilderCache.release(sb2), new Throwable());
        }
    }

    public final void A4(int i, long j, String str) {
        this.a.putLong(e4(i, str), Long.valueOf(j));
    }

    public final String i4(int i, String str, boolean z) {
        String str2;
        boolean zIsEncrypt = getIMDBHelper().isEncrypt();
        if (z) {
            str2 = "_split_v2";
        } else if (zIsEncrypt) {
            str2 = "_encrypt";
        } else {
            str2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(e4(i, str));
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public final Object Q3(int i, Object obj, String str) {
        if (obj instanceof Boolean) {
            return Boolean.valueOf(this.a.getBoolean(g4(i, str), ((Boolean) obj).booleanValue()));
        }
        if (obj instanceof Integer) {
            return Integer.valueOf(this.a.getInt(g4(i, str), ((Integer) obj).intValue()));
        }
        if (obj instanceof Long) {
            return Long.valueOf(this.a.getLong(g4(i, str), (Long) obj));
        }
        if (obj instanceof Float) {
            return this.a.getFloat(g4(i, str), (Float) obj);
        }
        if (obj instanceof String) {
            return this.a.getString(g4(i, str), (String) obj);
        }
        throw new RuntimeException("SPUtils getValue type error");
    }

    public final void X4(int i, Object obj, String str) {
        if (obj instanceof Boolean) {
            this.a.putBoolean(g4(i, str), ((Boolean) obj).booleanValue());
            return;
        }
        if (obj instanceof Integer) {
            this.a.putInt(g4(i, str), ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            this.a.putLong(g4(i, str), (Long) obj);
        } else if (obj instanceof Float) {
            this.a.putFloat(g4(i, str), (Float) obj);
        } else {
            if (obj instanceof String) {
                this.a.putString(g4(i, str), (String) obj);
                return;
            }
            throw new RuntimeException("SPUtils setValue type error");
        }
    }

    public final void x4(int i, int i2, long j) {
        String strE4 = e4(i, "error_cursor");
        ISP isp = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(i2);
        isp.putString(strE4, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("IMSDK_SPUtils key:");
        sb2.append(strE4);
        sb2.append(", cursor:");
        sb2.append(j);
        sb2.append(", count:");
        sb2.append(i2);
        logi(StringBuilderCache.release(sb2));
    }
}
