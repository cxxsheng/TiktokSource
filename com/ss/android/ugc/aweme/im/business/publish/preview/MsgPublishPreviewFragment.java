package com.ss.android.ugc.aweme.im.business.publish.preview;

import X.AbstractC1866010yY8;
import X.C0LC2;
import X.C0LC3;
import X.C0LCA;
import X.C1708190uRa;
import X.C1709040uSx;
import X.C1711860uXV;
import X.C1719990ukc;
import X.C1723450uqC;
import X.C1727080uw3;
import X.C1727110uw6;
import X.C1727140uw9;
import X.C1727150uwA;
import X.C1728470uyI;
import X.C1749990vX0;
import X.C19XI;
import X.C19XM;
import X.C19XN;
import X.C20433414qf;
import X.C2279871E5m;
import X.C543120LBr;
import X.C543150LBu;
import X.C543160LBv;
import X.InterfaceC1721500un3;
import X.InterfaceC1727170uwC;
import X.InterfaceC1728110uxi;
import X.InterfaceC1745160vPD;
import X.InterfaceC543170LBw;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgPublishExp;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgPublishPostInfoSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import com.ss.android.ugc.aweme.im.business.publish.MsgPublishMonitor;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS507S0200000_34;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class MsgPublishPreviewFragment extends AbstractC1866010yY8 implements InterfaceC1721500un3, InterfaceC1727170uwC {
    public static final C1727110uw6 A = new C1727110uw6();
    public SessionInfo e;
    public List<Message> f;
    public final Lazy g;
    public final Lazy h;
    public final C2279871E5m j;
    public final RipsScene k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10548m;
    public final Lazy n;
    public Dialog o;
    public RecyclerView p;
    public DmtStatusView q;
    public View r;
    public TextView s;

    /* renamed from: t, reason: collision with root package name */
    public ProgressBar f10549t;
    public boolean u;
    public boolean v;
    public Job w;
    public Job x;
    public int y;
    public final Lazy z;

    @Override // X.AbstractC1866010yY8
    public final String CV() {
        return "MsgPublishPreviewFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/publish/preview/MsgPublishPreviewFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MsgPublishPreviewFragment";
    }

    @Override // X.InterfaceC1721500un3
    public final InterfaceC1728110uxi getRipsContext() {
        return this.j;
    }

    @Override // X.InterfaceC1721500un3
    public final RipsScene getScene() {
        return this.k;
    }

    public MsgPublishPreviewFragment() {
        this(null, null);
    }

    @Override // X.InterfaceC1727170uwC
    public final C1727080uw3 GR() {
        return (C1727080uw3) this.h.getValue();
    }

    public final CellAdapterController MV() {
        return (CellAdapterController) this.l.getValue();
    }

    public final int OV() {
        return ((Number) this.z.getValue()).intValue();
    }

    public final MsgPublishMonitor PV() {
        return (MsgPublishMonitor) this.n.getValue();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        CellAdapterController cellAdapterControllerMV = MV();
        if (cellAdapterControllerMV != null) {
            cellAdapterControllerMV.onResume();
        }
    }

    public final void IV() {
        View view = this.r;
        if (view != null) {
            ViewExtensionsKt.makeGone(view);
        }
        Job job = this.x;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Dialog dialog = this.o;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
    }

    public final Integer KV() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return Integer.valueOf(arguments.getInt("action_type"));
        }
        return null;
    }

    public final String NV() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("entrance_from")) == null) {
            return "";
        }
        return string;
    }

    public final String getEnterFrom() {
        String string;
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            return "";
        }
        return string;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Job job = this.x;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        CellAdapterController cellAdapterControllerMV = MV();
        if (cellAdapterControllerMV != null) {
            cellAdapterControllerMV.onDestroy();
        }
        Dialog dialog = this.o;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public final void SV() {
        try {
            FragmentTransaction fragmentTransactionBeginTransaction = getParentFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.pu.pre2.MsgPublishPreviewFragment", "removeSelf", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "removeSelf failed: " + th);
        }
    }

    @Override // X.AbstractC1866010yY8, androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        CellAdapterController cellAdapterControllerMV = MV();
        if (cellAdapterControllerMV != null) {
            cellAdapterControllerMV.onHidden(z);
        }
    }

    public final void updateProgress(int i) {
        ProgressBar progressBar = this.f10549t;
        if (progressBar != null) {
            progressBar.setProgress(i);
        }
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(getString(R.string.__res_0x7f114688, Integer.valueOf(i)));
        }
    }

    public final IDuxToastOperation TV(String str) {
        String string = str;
        Context context = getContext();
        if (context == null) {
            return null;
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        if (string == null) {
            string = context.getString(R.string.__res_0x7f114039);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08300d);
        if (drawable != null) {
            drawable.setTint(-1);
        } else {
            drawable = null;
        }
        return DuxToastV2.makeShowSystemToast$default(duxToastV2, context, string, drawable, null, 0, false, null, false, 248, null);
    }

    public final void JV(String str) throws JSONException {
        String conversationId;
        String conversationId2;
        String conversationId3;
        Integer numValueOf;
        Long lValueOf;
        int i;
        String string;
        String str2;
        String conversationId4;
        Long lValueOf2;
        Long avatarUid;
        SingleSessionInfo singleSessionInfo;
        C0LC3 c0lc3;
        List<String> listLIZJ;
        CellAdapterController cellAdapterControllerMV;
        List<Message> listLJIILLIIL;
        List list;
        String string2;
        String string3;
        String conversationId5;
        Map mapMutableMapOf = null;
        IMLog2.LIZ(IMModuleTag.GROUP_MSG_PUBLISH, "entering edit page...", null);
        SessionInfo sessionInfo = this.e;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
        } else {
            conversationId = null;
        }
        String str3 = "";
        if (conversationId == null) {
            conversationId = "";
        }
        EventBusWrapper.post(new C0LCA(conversationId));
        Pair[] pairArr = new Pair[1];
        SessionInfo sessionInfo2 = this.e;
        if (sessionInfo2 == null || (conversationId2 = sessionInfo2.getConversationId()) == null) {
            conversationId2 = "";
        }
        pairArr[0] = TuplesKt.to("conversation_id", conversationId2);
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (this.u) {
            SessionInfo sessionInfo3 = this.e;
            if (sessionInfo3 != null) {
                conversationId5 = sessionInfo3.getConversationId();
            } else {
                conversationId5 = null;
            }
            C1708190uRa.LIZ(conversationId5, mapMutableMapOf2);
            mapMutableMapOf2.put("format_entrance", NV());
        } else {
            Integer numKV = KV();
            int value = ActionType.PET_AI.getValue();
            if (numKV != null && numKV.intValue() == value) {
                C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                SessionInfo sessionInfo4 = this.e;
                if (sessionInfo4 != null) {
                    conversationId3 = sessionInfo4.getConversationId();
                } else {
                    conversationId3 = null;
                }
                Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId3);
                mapMutableMapOf2.put("params_for_special", "hamlet");
                String str4 = ProfileManager.VERSION;
                mapMutableMapOf2.put("is_pet_ai_msg_publish", ProfileManager.VERSION);
                String str5 = "0";
                if (!C1719990ukc.LIZIZ.LIZIZ().LIZLLL(conversationLJII)) {
                    str4 = "0";
                }
                mapMutableMapOf2.put("is_open_pet_ai", str4);
                List<Message> list2 = this.f;
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                mapMutableMapOf2.put("msg_cnt", C1749990vX0.LJ(numValueOf));
                List<Message> list3 = this.f;
                if (list3 != null) {
                    if ((list3 instanceof Collection) && list3.isEmpty()) {
                        i = 0;
                    } else {
                        Iterator<T> it = list3.iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (C1709040uSx.LJIILL((Message) it.next()) && (i = i + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    String string4 = Integer.valueOf(i).toString();
                    if (string4 != null) {
                        str5 = string4;
                    }
                }
                mapMutableMapOf2.put("pet_ai_msg_cnt", str5);
                if (conversationLJII != null) {
                    lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
                } else {
                    lValueOf = null;
                }
                mapMutableMapOf2.put("conversation_short_id", C1749990vX0.LJ(lValueOf));
            }
        }
        InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null && (string3 = arguments.getString("shoot_way")) != null) {
            str3 = string3;
        }
        Bundle arguments2 = getArguments();
        String str6 = "group_message_publish_preview_page";
        if (arguments2 == null || (string = arguments2.getString("shoot_enter_from")) == null) {
            string = "group_message_publish_preview_page";
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string2 = arguments3.getString("shoot_enter_from")) != null) {
            str6 = string2;
        }
        Integer numKV2 = KV();
        ActionType actionType = ActionType.PET_AI;
        int value2 = actionType.getValue();
        if (numKV2 == null || numKV2.intValue() != value2 || !IMPetAIMsgPublishPostInfoSetting.LIZIZ) {
            Pair[] pairArr2 = new Pair[1];
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("action_type", KV());
            SessionInfo sessionInfo5 = this.e;
            if (sessionInfo5 != null && sessionInfo5.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            jSONObject.put("conversation_type", str2);
            jSONObject.put("ui_info", this.y);
            if (this.u) {
                SessionInfo sessionInfo6 = this.e;
                if ((sessionInfo6 instanceof SingleSessionInfo) && (singleSessionInfo = (SingleSessionInfo) sessionInfo6) != null) {
                    avatarUid = singleSessionInfo.getAvatarUid();
                } else {
                    avatarUid = null;
                }
                jSONObject.put("avatar_uid", avatarUid);
            } else {
                C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
                SessionInfo sessionInfo7 = this.e;
                if (sessionInfo7 != null) {
                    conversationId4 = sessionInfo7.getConversationId();
                } else {
                    conversationId4 = null;
                }
                Conversation conversationLJII2 = c20433414qfLIZ2.LJII(conversationId4);
                if (conversationLJII2 != null) {
                    lValueOf2 = Long.valueOf(conversationLJII2.getConversationShortId());
                } else {
                    lValueOf2 = null;
                }
                jSONObject.put("conversation_short_id", lValueOf2);
            }
            pairArr2[0] = TuplesKt.to("im_msg_post", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
        }
        C543120LBr c543120LBr = new C543120LBr(str3, string, str6, mapMutableMapOf, mapMutableMapOf2);
        C543150LBu c543150LBu = new C543150LBu(Boolean.TRUE, Boolean.FALSE);
        C0LC2 c0lc2 = new C0LC2();
        c0lc2.LIZ = new InterfaceC543170LBw() { // from class: X.0LC7
            @Override // X.InterfaceC543170LBw
            public final void LIZIZ(Function1<? super String, Unit> internalToast) {
                Intrinsics.checkNotNullParameter(internalToast, "internalToast");
                this.LIZ.PV().LIZIZ(MsgPublishMonitor.Stage.PUBLISH);
                String string5 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1146b3);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                internalToast.invoke(string5);
                Dialog dialog = this.LIZ.o;
                if (dialog != null) {
                    dialog.dismiss();
                }
            }

            @Override // X.InterfaceC543170LBw
            public final void LIZ(AbstractC543180LBx result, Function1<? super String, Unit> internalToast) {
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(internalToast, "internalToast");
                if (result instanceof C543190LBy) {
                    MsgPublishMonitor msgPublishMonitorPV = this.LIZ.PV();
                    msgPublishMonitorPV.LIZJ.putLong("duration", System.currentTimeMillis() - msgPublishMonitorPV.LIZLLL);
                    msgPublishMonitorPV.LIZJ.putInt("success", 1);
                    PlatformAbility.LIZIZ.getMobEvent().LJIJJLI("im_msg_publish", msgPublishMonitorPV.LIZJ);
                    String string5 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f1144e8);
                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                    internalToast.invoke(string5);
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("publish success: ");
                    sb.append(((C543190LBy) result).LIZ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    return;
                }
                if (!(result instanceof C0LC0)) {
                    return;
                }
                C0LC0 c0lc0 = (C0LC0) result;
                this.LIZ.PV().LIZ(c0lc0.LIZ.toString());
                IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MSG_PUBLISH;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("publish failed: ");
                sb2.append(c0lc0.LIZ);
                IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            }
        };
        C543160LBv c543160LBv = new C543160LBv(str, c543120LBr, c543150LBu, c0lc2);
        Integer numKV3 = KV();
        int value3 = actionType.getValue();
        if (numKV3 != null && numKV3.intValue() == value3 && (listLIZJ = IMPetAIMsgPublishExp.LIZ().LIZJ()) != null && !listLIZJ.isEmpty() && (cellAdapterControllerMV = MV()) != null && (listLJIILLIIL = cellAdapterControllerMV.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) != null) {
            Iterator<T> it2 = listLJIILLIIL.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (C1709040uSx.LJIILL((Message) next)) {
                    if (next != null) {
                        List<String> listLIZJ2 = IMPetAIMsgPublishExp.LIZ().LIZJ();
                        if (listLIZJ2 != null) {
                            list = CollectionsKt___CollectionsKt.toList(listLIZJ2);
                        } else {
                            list = null;
                        }
                        c0lc3 = new C0LC3(list);
                    }
                }
            }
            c0lc3 = null;
        } else {
            c0lc3 = null;
        }
        avTools.LJJIIZ(activity, c543160LBv, c0lc3);
    }

    public MsgPublishPreviewFragment(SessionInfo sessionInfo, List<Message> list) {
        this.e = sessionInfo;
        this.f = list;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 701));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 700));
        this.j = new C2279871E5m();
        this.k = RipsScene.ChatRoom;
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 699));
        this.f10548m = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 120));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 119));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(163));
    }

    /* JADX WARN: Type inference failed for: r0v32, types: [X.0LLJ] */
    public final Object RV(Bitmap bitmap, Continuation<? super String> continuation) {
        long jMax;
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        IMLog2.LIZ(IMModuleTag.GROUP_MSG_PUBLISH, "start producing video...", null);
        C1711860uXV c1711860uXV = (C1711860uXV) this.f10548m.getValue();
        c1711860uXV.getClass();
        c1711860uXV.LJIIIIZZ = System.currentTimeMillis();
        MsgPublishMonitor msgPublishMonitorPV = PV();
        int iLIZJ = IMMsgPublishConfigSetting.LIZLLL().LIZJ();
        int iLIZIZ = IMMsgPublishConfigSetting.LIZLLL().LIZIZ();
        int iLJ = IMMsgPublishConfigSetting.LIZLLL().LJ();
        msgPublishMonitorPV.LIZJ.putInt("fps", iLIZJ);
        msgPublishMonitorPV.LIZJ.putInt("bitrate", iLIZIZ);
        msgPublishMonitorPV.LIZJ.putInt("scroll_time_per_page", iLJ);
        InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            String strLJFF = IMMsgPublishConfigSetting.LIZJ().LJFF();
            float height = bitmap.getHeight() / ((bitmap.getWidth() * 16.0f) / 9);
            if (height <= 1.0f) {
                jMax = 4000;
            } else {
                jMax = Math.max(4000L, (long) (height * IMMsgPublishConfigSetting.LIZLLL().LJ()));
            }
            avTools.LJJIJ(activity, new C19XI(bitmap, strLJFF, new C19XM(jMax, Boxing.boxInt(IMMsgPublishConfigSetting.LIZLLL().LIZJ()), Boxing.boxInt(IMMsgPublishConfigSetting.LIZLLL().LIZIZ()), Boxing.boxFloat(IMMsgPublishConfigSetting.LIZLLL().LIZ()), Boxing.boxInt(IMMsgPublishConfigSetting.LIZLLL().LJ())), new C1727150uwA(0), new C19XN(this) { // from class: X.0LLJ
                public final /* synthetic */ MsgPublishPreviewFragment LIZIZ;

                @Override // X.C19XN
                public final void LIZIZ(final float f) {
                    View view;
                    if (JobKt.isActive(safeContinuation.getContext()) && (view = this.LIZIZ.getView()) != null) {
                        final MsgPublishPreviewFragment msgPublishPreviewFragment = this.LIZIZ;
                        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LLK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                msgPublishPreviewFragment.updateProgress((int) Math.ceil(2 + (f * 98)));
                            }
                        });
                    }
                }

                @Override // X.C19XN
                public final void LIZ(String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("produce video failed: ");
                    sb.append(errorMsg);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                    if (JobKt.isActive(safeContinuation.getContext())) {
                        View view = this.LIZIZ.getView();
                        if (view != null) {
                            final MsgPublishPreviewFragment msgPublishPreviewFragment = this.LIZIZ;
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LLL
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    msgPublishPreviewFragment.TV(null);
                                }
                            });
                        }
                        C1711860uXV c1711860uXV2 = (C1711860uXV) this.LIZIZ.f10548m.getValue();
                        c1711860uXV2.LJI();
                        c1711860uXV2.LIZJ("status", "failure");
                        c1711860uXV2.report();
                        this.LIZIZ.PV().LIZ(errorMsg);
                        Continuation<String> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(null);
                        continuation2.resumeWith(null);
                    }
                }

                {
                    this.LIZIZ = this;
                }

                @Override // X.C19XN
                public final void LIZJ(String videoPath, String imagePath) {
                    Intrinsics.checkNotNullParameter(videoPath, "videoPath");
                    Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                    IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("produce video success: ");
                    sb.append(videoPath);
                    sb.append(", ");
                    sb.append(imagePath);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (JobKt.isActive(safeContinuation.getContext())) {
                        C1711860uXV c1711860uXV2 = (C1711860uXV) this.LIZIZ.f10548m.getValue();
                        c1711860uXV2.LJI();
                        c1711860uXV2.LIZJ("status", "success");
                        c1711860uXV2.report();
                        Continuation<String> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(videoPath);
                        continuation2.resumeWith(videoPath);
                    }
                }
            }));
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ALambdaS507S0200000_34 aLambdaS507S0200000_34 = new ALambdaS507S0200000_34(this, view, 89);
        C1727140uw9 c1727140uw9 = (C1727140uw9) this.g.getValue();
        SessionInfo sessionInfo = this.e;
        SessionInfo sessionInfo2 = c1727140uw9.a;
        if (sessionInfo2 == null) {
            if (sessionInfo != null) {
                c1727140uw9.a = sessionInfo;
            } else {
                sessionInfo = null;
            }
        } else {
            sessionInfo = sessionInfo2;
        }
        this.e = sessionInfo;
        C1727140uw9 c1727140uw92 = (C1727140uw9) this.g.getValue();
        List<Message> list = this.f;
        List<Message> list2 = c1727140uw92.b;
        if (list2 == null) {
            if (list != null) {
                c1727140uw92.b = list;
            } else {
                list = null;
            }
        } else {
            list = list2;
        }
        this.f = list;
        Integer numKV = KV();
        int value = ActionType.FORMAT.getValue();
        boolean z2 = true;
        if (numKV != null && numKV.intValue() == value) {
            z = true;
        } else {
            z = false;
        }
        this.u = z;
        Integer numKV2 = KV();
        int value2 = ActionType.PET_AI.getValue();
        if (numKV2 == null || numKV2.intValue() != value2) {
            z2 = false;
        }
        this.v = z2;
        if (KV() == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "show failed, actionType is null");
            SV();
            return;
        }
        if (sessionInfo == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "show failed, session is null");
            SV();
            return;
        }
        Bundle arguments = getArguments();
        if (arguments != null && arguments.getString("shoot_way") != null) {
            aLambdaS507S0200000_34.invoke(sessionInfo);
        } else {
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "show failed, shootWay is null");
            SV();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d181f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC1721500un3
    public final <S extends State, L extends BasicRipsLogic<S>, T extends RipsUI<L, S>> void bindInternal(T t2, int i, Class<T> cls, Class<L> cls2, Class<S> cls3) {
        C1728470uyI.LIZ(this, t2, i, cls, cls2, cls3);
    }
}
