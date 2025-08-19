package com.ss.android.ugc.aweme.profile.util;

import X.C0UM4;
import X.C10RI;
import X.C19948512ue;
import com.bytedance.android.ug.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartPostLoadCntHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PostLoadType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PostLoadType[] $VALUES;
        public static final PostLoadType LOAD_MORE;
        public static final PostLoadType REFRESH;

        public static EnumEntries<PostLoadType> getEntries() {
            return $ENTRIES;
        }

        public static PostLoadType[] values() {
            return (PostLoadType[]) $VALUES.clone();
        }

        static {
            PostLoadType postLoadType = new PostLoadType("REFRESH", 0);
            REFRESH = postLoadType;
            PostLoadType postLoadType2 = new PostLoadType("LOAD_MORE", 1);
            LOAD_MORE = postLoadType2;
            PostLoadType[] postLoadTypeArr = {postLoadType, postLoadType2};
            $VALUES = postLoadTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(postLoadTypeArr);
        }

        public static PostLoadType valueOf(String str) {
            return (PostLoadType) Enum.valueOf(PostLoadType.class, str);
        }

        public PostLoadType(String str, int i) {
        }
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Log.d("SmartPostLoadCntHelper", msg);
    }

    public static int LIZ(PostLoadType type, Function1 inputParam) {
        String str;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(inputParam, "inputParam");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("客态开始预测");
        sb.append(type);
        sb.append(" rawData=");
        sb.append(0);
        LIZIZ(StringBuilderCache.release(sb));
        try {
            SmartService service = SmartServiceManager.Companion.instance().getService("smart_user_page_req_cnt");
            if (service != null && service.enable()) {
                SmartInputData smartInputData = new SmartInputData(0, 1, null);
                Map<String, Object> mapImportantMap = smartInputData.importantMap();
                inputParam.invoke(mapImportantMap);
                int i = C0UM4.LIZ[type.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        return 0;
                    }
                    str = "load_more";
                } else {
                    str = "first_brush";
                }
                mapImportantMap.put("trigger_type", str);
                SmartOutputData smartOutputDataRunSync = service.runSync(smartInputData);
                if (smartOutputDataRunSync != null && smartOutputDataRunSync.success()) {
                    Object extData = smartOutputDataRunSync.getExtData("cnt");
                    if (extData != null && (extData instanceof Integer)) {
                        int iIntValue = ((Number) extData).intValue();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("客态 type=");
                        sb2.append(type);
                        sb2.append(" 预测成功 预测数量=");
                        sb2.append(((Number) extData).intValue());
                        sb2.append(' ');
                        LIZIZ(StringBuilderCache.release(sb2));
                        if (iIntValue <= 0) {
                            return 0;
                        }
                        return iIntValue;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("客态 type=");
                    sb3.append(type);
                    sb3.append(" 预测失败 直接返回");
                    sb3.append(0);
                    LIZIZ(StringBuilderCache.release(sb3));
                    return 0;
                }
                LIZIZ("预测失败了");
                return 0;
            }
            LIZIZ("服务不可用，失败了");
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.uti.sma42", "guspolocnt", "java/lang/Throwable", ProfileManager.VERSION);
            C10RI.LIZIZ(th);
            return 0;
        }
    }

    public static void LIZLLL(int i, int i2, boolean z, Aweme aweme, int i3, int i4) {
        String aid;
        String str;
        String aid2;
        String authorUid;
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(Integer.valueOf(i), "total_count");
        c19948512ue.LJIIJJI(Integer.valueOf(i2), "max_aweme_index");
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c19948512ue.LJIIJJI(aid, "enter_aweme_id");
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        c19948512ue.LJIIJJI(str2, "author_id");
        c19948512ue.LJIIJJI(Integer.valueOf(i3), "first_visible_pos");
        c19948512ue.LJIIJJI(Integer.valueOf(i4), "last_visible_pos");
        if (z) {
            str = "exit_my_detail";
        } else {
            str = "exit_user_detail";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeaveProfile isMySelf=");
        sb.append(z);
        sb.append(" 离开个人页 加载的作品数=");
        sb.append(i);
        sb.append(" 最大可见位置=");
        sb.append(i2);
        sb.append(" enterAwemeId:");
        String authorUid2 = null;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        sb.append(" userId:");
        if (aweme != null) {
            authorUid2 = aweme.getAuthorUid();
        }
        sb.append(authorUid2);
        LIZIZ(StringBuilderCache.release(sb));
        SmartServiceManager.Companion.instance().onNotifyCommonEvent(str, c19948512ue);
    }

    public static void LIZJ(int i, int i2, boolean z, boolean z2, String str, String str2, long j) {
        String str3;
        String str4;
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(Long.valueOf(j), "duration");
        c19948512ue.LJIIJJI(Integer.valueOf(i), "req_count");
        c19948512ue.LJIIJJI(Integer.valueOf(i2), "res_count");
        c19948512ue.LJIIJJI(Boolean.valueOf(z), "is_preload_data");
        String str5 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        c19948512ue.LJIIJJI(str3, "enter_aweme_id");
        if (str2 != null) {
            str5 = str2;
        }
        c19948512ue.LJIIJJI(str5, "author_id");
        if (z2) {
            str4 = "my_detail_load_more";
        } else {
            str4 = "user_detail_load_more";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoadMore isMySelf=");
        sb.append(z2);
        sb.append(" load完成以后 时间=");
        sb.append(j);
        sb.append(" 请求数=");
        sb.append(i);
        sb.append(" 返回数=");
        sb.append(i2);
        sb.append(" 是否是预加载=");
        sb.append(z);
        sb.append(" enterAwemeId:");
        sb.append(str);
        sb.append(" userId:");
        sb.append(str2);
        LIZIZ(StringBuilderCache.release(sb));
        SmartServiceManager.Companion.instance().onNotifyCommonEvent(str4, c19948512ue);
    }
}
