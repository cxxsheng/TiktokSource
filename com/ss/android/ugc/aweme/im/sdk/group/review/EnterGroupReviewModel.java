package com.ss.android.ugc.aweme.im.sdk.group.review;

import X.C0FF8;
import X.C0G80;
import X.C1723450uqC;
import X.C1748690vUu;
import X.C1838840xqJ;
import X.C20433414qf;
import X.C531960Kmt;
import X.C561130Lsq;
import X.C561140Lsr;
import X.C561160Lst;
import X.C561170Lsu;
import X.C561220Lsz;
import X.HandlerC503780JiX;
import Y.AObjectS495S0100000_13;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationAuditListResult;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ConversationApplyInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.group.api.model.common.GroupOwnerABConstantsKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class EnterGroupReviewModel extends C0G80<List<? extends C561140Lsr>> {
    public static final /* synthetic */ int h = 0;
    public final C561130Lsq a;
    public final long b;
    public boolean c;
    public long d;
    public boolean e;
    public List<C561140Lsr> f;
    public final HandlerC503780JiX g;

    @Override // X.C0G80
    public final boolean checkParams(Object... p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return true;
    }

    public final void LJIILL(List<ConversationApplyInfo> result) {
        List list;
        List<String> listSplit$default;
        String string;
        String str;
        Integer numLIZIZ;
        Long lLIZ;
        String string2;
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        Intrinsics.checkNotNullParameter(result, "result");
        ArrayList arrayList3 = new ArrayList();
        for (final ConversationApplyInfo model : result) {
            final C561140Lsr c561140Lsr = new C561140Lsr();
            AObjectS495S0100000_13 aObjectS495S0100000_13 = new AObjectS495S0100000_13(this, 2);
            Intrinsics.checkNotNullParameter(model, "model");
            c561140Lsr.LIZIZ = model.user_id.toString();
            Long apply_id = model.apply_id;
            Intrinsics.checkNotNullExpressionValue(apply_id, "apply_id");
            c561140Lsr.LJ = apply_id.longValue();
            c561140Lsr.LJFF = model.apply_status;
            c561140Lsr.LJIILJJIL = aObjectS495S0100000_13;
            Long create_time = model.create_time;
            Intrinsics.checkNotNullExpressionValue(create_time, "create_time");
            c561140Lsr.LJI = create_time.longValue();
            c561140Lsr.LIZLLL = model.conv_short_id.toString();
            String str2 = model.ext.get("source_type");
            String str3 = model.ext.get("fans_tag");
            c561140Lsr.LJII = new ArrayList<>();
            String string3 = null;
            if (StringsKt__StringsJVMKt.equals$default(str2, "28", false, 2, null) && (arrayList2 = c561140Lsr.LJII) != null) {
                arrayList2.add("搜索发现");
            }
            c561140Lsr.LJIILL = model.ext.get("group_audit_answer");
            Object objLIZJ = JsonParseUtils.LIZJ(str3, List.class);
            if (objLIZJ instanceof List) {
                list = (List) objLIZJ;
            } else {
                list = null;
            }
            if (C1748690vUu.LIZIZ(list) && (arrayList = c561140Lsr.LJII) != null) {
                Intrinsics.checkNotNull(list);
                arrayList.addAll(list);
            }
            C1838840xqJ.LIZIZ.LIZJ().LJIIIIZZ();
            if (((Boolean) C531960Kmt.LIZ.LIZIZ(model.conv_short_id.toString(), GroupOwnerABConstantsKt.LJIIJJI)).booleanValue() && (str = model.ext.get("invitation")) != null) {
                try {
                    C561160Lst c561160Lst = (C561160Lst) JsonParseUtils.LIZJ(str, C561160Lst.class);
                    if (c561160Lst != null && (numLIZIZ = c561160Lst.LIZIZ()) != null) {
                        c561140Lsr.LJIJ = numLIZIZ.intValue();
                        C561170Lsu c561170LsuLIZ = c561160Lst.LIZ();
                        if (c561170LsuLIZ != null && (lLIZ = c561170LsuLIZ.LIZ()) != null && (string2 = lLIZ.toString()) != null) {
                            c561140Lsr.LJIIZILJ = string2;
                            C0FF8 c0ff8 = new C0FF8();
                            c0ff8.LIZ.LIZ = String.valueOf(c561140Lsr.LJIIZILJ);
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LJ = "ApplyModel-initInvitor";
                            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS897S0100000_13(c561140Lsr, 516));
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.gr.rev3.ApplyModel", "initInvitor", "java/lang/Throwable", ProfileManager.VERSION);
                    IMLog2.LIZJ(IMModuleTag.GROUP_SETTING, "apply model initInvitor fail: " + th);
                }
            }
            String str4 = model.ext.get("30d_order_cnt");
            if (str4 != null) {
                Integer.parseInt(str4);
            }
            String str5 = model.ext.get("fans_tag_track");
            c561140Lsr.LJIIIIZZ = str5;
            if (str5 == null) {
                c561140Lsr.LJIIIIZZ = "";
            }
            if (model.user_id != null && c561140Lsr.LIZ == null) {
                C0FF8 c0ff82 = new C0FF8();
                Long l = model.user_id;
                if (l != null) {
                    string = l.toString();
                } else {
                    string = null;
                }
                UserRequestParam userRequestParam2 = c0ff82.LIZ;
                userRequestParam2.LIZ = string;
                userRequestParam2.LIZIZ = model.sec_uid;
                UserRequestParam userRequestParam3 = c0ff82.LIZ;
                userRequestParam3.LJ = "ApplyModel-from";
                IMUserRepository.LJIILJJIL(userRequestParam3, new ALambdaS897S0100000_13(c561140Lsr, 515));
            }
            if (model.ext.get("adv_user") != null) {
                c561140Lsr.LJIIJJI = model.ext.get("adv_user");
                String str6 = model.ext.get("adv_action_schema");
                if (str6 != null) {
                    listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str6, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = null;
                }
                c561140Lsr.LJIIL = listSplit$default;
            } else if (model.ext.get("in_other_group") != null) {
                c561140Lsr.LJIIJ = model.ext.get("in_other_group");
            }
            Map<String, String> ext = model.ext;
            Intrinsics.checkNotNullExpressionValue(ext, "ext");
            c561140Lsr.LJIJI = MapsKt__MapsKt.toMutableMap(ext);
            if (model.conv_short_id != null && c561140Lsr.LIZJ == null) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                Long l2 = model.conv_short_id;
                if (l2 != null) {
                    string3 = l2.toString();
                }
                c20433414qfLIZ.LJIIIIZZ(string3, new IRequestListener<Conversation>() { // from class: X.0Lss
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("apply model getConversationAsync fail ");
                        sb.append(iMError);
                        IMLog.i(StringBuilderCache.release(sb));
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Long l3;
                        Conversation conversation2 = conversation;
                        C561140Lsr c561140Lsr2 = c561140Lsr;
                        c561140Lsr2.LIZJ = conversation2;
                        if (conversation2 != null) {
                            c561140Lsr2.LIZ();
                            return;
                        }
                        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
                        ConversationApplyInfo conversationApplyInfo = model;
                        if (conversationApplyInfo != null) {
                            l3 = conversationApplyInfo.conv_short_id;
                        } else {
                            l3 = null;
                        }
                        String strValueOf = String.valueOf(l3);
                        Long conv_short_id = model.conv_short_id;
                        Intrinsics.checkNotNullExpressionValue(conv_short_id, "conv_short_id");
                        long jLongValue = conv_short_id.longValue();
                        final C561140Lsr c561140Lsr3 = c561140Lsr;
                        c20433414qfLIZ2.LJJ(jLongValue, new IRequestListener<Conversation>() { // from class: X.0Lsv
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation3) {
                                C561140Lsr c561140Lsr4 = c561140Lsr3;
                                c561140Lsr4.LIZJ = conversation3;
                                c561140Lsr4.LIZ();
                            }
                        }, strValueOf);
                    }
                });
            }
            arrayList3.add(c561140Lsr);
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(arrayList3);
        this.f = arrayList4;
    }

    public EnterGroupReviewModel(C561130Lsq adapter, long j) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = adapter;
        this.b = j;
        this.c = true;
        this.f = new ArrayList();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0JiX
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                Collection collection;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    if (msg.what == 5 && (collection = this.r.a.mItems) != null && !collection.isEmpty()) {
                        this.r.a.notifyDataSetChanged();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "EnterGroupReviewModel_<init>_handler");
        this.g = (HandlerC503780JiX) transmitHandler;
    }

    public static final class Companion {
        public static void LIZ(List list, Function0 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            HashSet hashSet = new HashSet();
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    hashSet.add(((ConversationApplyInfo) it.next()).sec_uid);
                }
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LJ = "EnterGroupReviewModel";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) hashSet);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZLLL = mutableList;
            IMUserRepository.LJIILLIIL(userRequestParam, new ALambdaS888S0100000_4(callback, (Function0<Unit>) 295));
        }
    }

    public final void LJIIJJI(boolean z, boolean z2, IMError iMError, long j, long j2, long j3, ConversationAuditListResult conversationAuditListResult) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        List<ConversationApplyInfo> list;
        C561220Lsz c561220Lsz = C561220Lsz.LIZIZ;
        String strValueOf = String.valueOf(this.b);
        String strJoinToString$default = null;
        if (iMError != null) {
            numValueOf = Integer.valueOf(iMError.getStatus());
            numValueOf2 = Integer.valueOf(iMError.getCode());
        } else {
            numValueOf = null;
            numValueOf2 = null;
        }
        JSONObject jSONObject = new JSONObject();
        if (conversationAuditListResult != null && (list = conversationAuditListResult.LIZIZ) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS367S0000000_13.get$arr$(163), 30, null);
        }
        jSONObject.put("apply_ids", strJoinToString$default);
        C561220Lsz.LIZIZ(c561220Lsz, "scene_setting_apply_approve", strValueOf, z, z2, numValueOf, numValueOf2, j, j2, j3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
