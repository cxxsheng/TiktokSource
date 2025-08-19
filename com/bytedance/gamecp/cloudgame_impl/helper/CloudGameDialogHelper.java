package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1208;
import X.AnonymousClass1258;
import X.C07WX;
import X.C122J;
import X.C124W;
import X.C125C;
import X.C12CK;
import X.C1758030vjy;
import X.C1791230wbW;
import X.C19545211Sd;
import X.C19662011pX;
import X.C19693911ug;
import X.C197349123c;
import X.C197367123u;
import X.C19758012Bz;
import X.C1EWE;
import X.C826900WPd;
import X.InterfaceC197421125w;
import X.InterfaceC197466127p;
import X.RunnableC648250POa;
import Y.ACListenerS111S0300000_39;
import Y.ACListenerS260S0200000_39;
import Y.ACListenerS63S1200000_39;
import Y.AConsumerS126S0100000_39;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.view.KeyEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.common.utils.Sp;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.im.TeamPlayTeamInfoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import com.bytedance.gamecp.cloudgame_impl.api.LiveCloudGameApi;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameAnnouncementDialog;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.utils.CloudGameContext;
import com.bytedance.gamecp.cloudgame_impl.view.AntiAddictionDialog;
import com.bytedance.gamecp.cloudgame_impl.view.ExitGuideFullscreenDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS40S1101000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class CloudGameDialogHelper extends AbstractC197420125v {
    public static final /* synthetic */ int i = 0;
    public ExitGuideFullscreenDialog c;
    public HybridCard d;
    public boolean e;
    public CloudGameAnnouncementDialog f;
    public final List<Dialog> g;
    public final List<DialogFragment> h;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        HybridCard hybridCard = this.d;
        if (hybridCard != null) {
            hybridCard.release();
            this.d = null;
        }
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIZ() {
        HybridCard hybridCard = this.d;
        if (hybridCard != null) {
            hybridCard.release();
            this.d = null;
        }
        ThreadUtils.LIZJ(new RunnableC648250POa(this));
    }

    public final String LJIIJJI() {
        IXPlayApiForLive.IResolutionInfo currentResolutionInfo;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            currentResolutionInfo = iXPlayApiForLiveLJFF.getCurrentResolutionInfo();
        } else {
            currentResolutionInfo = null;
        }
        if (currentResolutionInfo instanceof IXPlayApiForLive.VirtualResolutionInfo) {
            return "auto";
        }
        return "no_auto";
    }

    public final void LJIJ() {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        Context context = null;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        }
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134ab);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            AntiAddictionDialog antiAddictionDialog = new AntiAddictionDialog(strLJIIJ);
            antiAddictionDialog.setContent(C826900WPd.LJIIJ(R.string.__res_0x7f11346e));
            antiAddictionDialog.setTitle(C826900WPd.LJIIJ(R.string.__res_0x7f11346d));
            antiAddictionDialog.setOnButtonClickListener(new ALambdaS870S0100000_39(this, 203));
            antiAddictionDialog.show(supportFragmentManager, "AntiAddictionDialog");
        }
    }

    public final void LJIIJ(Dialog dialog) {
        dialog.dismiss();
        ((ArrayList) this.g).remove(dialog);
    }

    public final void LJIIL(Dialog dialog) {
        if (dialog != null) {
            ((ArrayList) this.g).add(dialog);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameDialogHelper(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.g = new ArrayList();
        this.h = new ArrayList();
    }

    public final void LJIJJ(String reason) {
        Context context;
        String str;
        Object objNewInstance;
        Object objNewInstance2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(reason, "reason");
        AnonymousClass1258 anonymousClass1258 = this.a;
        CloudGameStartParam cloudGameStartParam = anonymousClass1258.LJJJJ;
        Object obj = null;
        if (cloudGameStartParam != null && cloudGameStartParam.LJJJLZIJ != null) {
            if (cloudGameStartParam != null) {
                str = cloudGameStartParam.LJJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "discover_card")) {
                CloudGameSubscriptionHelper cloudGameSubscriptionHelper = this.a.LJJIFFI;
                final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(this, 393);
                cloudGameSubscriptionHelper.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(cloudGameSubscriptionHelper.a.LJJII);
                sb.append('_');
                sb.append(cloudGameSubscriptionHelper.LJIIJ());
                String identifier = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(identifier, "identifier");
                String str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
                SharedPreferences sharedPreferencesLIZIZ = Sp.LIZIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key_subscribe_guide_");
                sb2.append('-');
                sb2.append(identifier);
                sb2.append("-lastShowDate");
                String strRelease = StringBuilderCache.release(sb2);
                if (String.class == String.class) {
                    objNewInstance = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ, strRelease);
                } else if (String.class == Boolean.class) {
                    Object objValueOf = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ, strRelease, false));
                    if (!(objValueOf instanceof String)) {
                        objValueOf = null;
                    }
                    objNewInstance = (String) objValueOf;
                } else if (String.class == Float.class) {
                    Object objValueOf2 = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ, strRelease));
                    if (!(objValueOf2 instanceof String)) {
                        objValueOf2 = null;
                    }
                    objNewInstance = (String) objValueOf2;
                } else if (String.class == Long.class) {
                    Object objValueOf3 = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ, strRelease));
                    if (!(objValueOf3 instanceof String)) {
                        objValueOf3 = null;
                    }
                    objNewInstance = (String) objValueOf3;
                } else if (String.class == Integer.class) {
                    Object objValueOf4 = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ, strRelease));
                    if (!(objValueOf4 instanceof String)) {
                        objValueOf4 = null;
                    }
                    objNewInstance = (String) objValueOf4;
                } else if (Set.class.isAssignableFrom(String.class)) {
                    Object objLJ = C1791230wbW.LJ(sharedPreferencesLIZIZ, strRelease, new HashSet());
                    if (!(objLJ instanceof String)) {
                        objLJ = null;
                    }
                    objNewInstance = (String) objLJ;
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("return type no support ");
                    sb3.append(Reflection.getOrCreateKotlinClass(String.class));
                    C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb3));
                    objNewInstance = String.class.newInstance();
                }
                SharedPreferences sharedPreferencesLIZIZ2 = Sp.LIZIZ();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("key_subscribe_guide_");
                sb4.append('-');
                sb4.append(identifier);
                sb4.append("-showCount");
                String strRelease2 = StringBuilderCache.release(sb4);
                if (Integer.class == String.class) {
                    String strLIZLLL = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ2, strRelease2);
                    if (strLIZLLL instanceof Integer) {
                        obj = strLIZLLL;
                    }
                    objNewInstance2 = (Integer) obj;
                } else if (Integer.class == Boolean.class) {
                    Boolean boolValueOf = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ2, strRelease2, false));
                    if (boolValueOf instanceof Integer) {
                        obj = boolValueOf;
                    }
                    objNewInstance2 = (Integer) obj;
                } else if (Integer.class == Float.class) {
                    Float fValueOf = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ2, strRelease2));
                    if (fValueOf instanceof Integer) {
                        obj = fValueOf;
                    }
                    objNewInstance2 = (Integer) obj;
                } else if (Integer.class == Long.class) {
                    Long lValueOf = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ2, strRelease2));
                    if (lValueOf instanceof Integer) {
                        obj = lValueOf;
                    }
                    objNewInstance2 = (Integer) obj;
                } else if (Integer.class == Integer.class) {
                    objNewInstance2 = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ2, strRelease2));
                } else if (Set.class.isAssignableFrom(Integer.class)) {
                    Set<String> setLJ = C1791230wbW.LJ(sharedPreferencesLIZIZ2, strRelease2, new HashSet());
                    if (setLJ instanceof Integer) {
                        obj = setLJ;
                    }
                    objNewInstance2 = (Integer) obj;
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("return type no support ");
                    sb5.append(Reflection.getOrCreateKotlinClass(Integer.class));
                    C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb5));
                    objNewInstance2 = Integer.class.newInstance();
                }
                Integer num = (Integer) objNewInstance2;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                if (Intrinsics.areEqual(str2, objNewInstance) && iIntValue >= 1) {
                    aLambdaS923S0100000_39.invoke(Boolean.FALSE);
                    return;
                }
                LiveCloudGameApi liveCloudGameApi = (LiveCloudGameApi) C12CK.LIZ().LIZIZ(LiveCloudGameApi.class);
                int iLJIIJ = cloudGameSubscriptionHelper.LJIIJ();
                String str3 = cloudGameSubscriptionHelper.d;
                if (str3 == null) {
                    str3 = "";
                }
                Disposable disposableSubscribe = AnonymousClass1208.LIZIZ(liveCloudGameApi.getSubscriptionModalStatus(iLJIIJ, str3)).doOnSubscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(cloudGameSubscriptionHelper, 404), 107)).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(cloudGameSubscriptionHelper, (CloudGameSubscriptionHelper) aLambdaS923S0100000_39, (Function1<? super Boolean, Unit>) 142), 107), new AConsumerS126S0100000_39((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameSubscriptionHelper$checkSubscriptionGuide$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        aLambdaS923S0100000_39.invoke(Boolean.FALSE);
                        return Unit.INSTANCE;
                    }
                }, 107));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                cloudGameSubscriptionHelper.c.LIZ(disposableSubscribe);
                return;
            }
            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
            if (interfaceC197421125w == null) {
                return;
            }
            interfaceC197421125w.LJJIIZ(CloudGameCloseReason.Companion.fromSuc("user_quit", CloudGameCloseStatus.USER_STOP));
            return;
        }
        InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
        if (interfaceC197421125w2 != null && (context = interfaceC197421125w2.context()) != null) {
            if (this.d != null) {
                LJIILIIL(null, null, null);
            } else {
                LJIILJJIL(context, reason);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, android.app.Dialog] */
    public final void LJIILJJIL(Context context, final String reason) {
        C124W c124wLIZJ;
        Dialog dialog;
        Window window;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (context == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(context, C826900WPd.LJIIJ(R.string.__res_0x7f113479), C826900WPd.LJIIJ(R.string.__res_0x7f113478), C826900WPd.LJIIJ(R.string.__res_0x7f1134a6), new ACListenerS63S1200000_39(this, reason, objectRef, 0), C826900WPd.LJIIJ(R.string.__res_0x7f11347c), new ACListenerS260S0200000_39(this, (CloudGameDialogHelper) objectRef, (Ref.ObjectRef<Dialog>) 2));
        objectRef.element = LJIIJJI;
        if (LJIIJJI != 0) {
            LJIIJJI.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.122I
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                    if (i2 == 4 && keyEvent.getAction() == 1) {
                        if (System.currentTimeMillis() - jCurrentTimeMillis < 1500) {
                            InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
                            if (interfaceC197421125w != null) {
                                interfaceC197421125w.LJJIIZ(CloudGameCloseReason.Companion.fromSuc(reason, CloudGameCloseStatus.USER_STOP));
                            }
                            return true;
                        }
                        dialogInterface.dismiss();
                        return true;
                    }
                    return false;
                }
            });
        }
        if (C19662011pX.LIZ() && (dialog = (Dialog) objectRef.element) != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            layoutParams.copyFrom(window.getAttributes());
            layoutParams.width = UtilityKotlinExtentionsKt.LIZJ(300);
            window.setAttributes(layoutParams);
        }
        Dialog dialog2 = (Dialog) objectRef.element;
        if (dialog2 != null) {
            LJIIL(dialog2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
        }
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLIIIL("normal_quit_window", "");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.app.Dialog] */
    public final void LJIILLIIL(Context context, Function0<Unit> restart) {
        Unit unit;
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        C124W c124wLIZJ;
        Intrinsics.checkNotNullParameter(restart, "restart");
        if (context == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(context, "温馨提示", C826900WPd.LJIIJ(R.string.__res_0x7f1134c1), C826900WPd.LJIIJ(R.string.__res_0x7f1134ab), new DialogInterface.OnClickListener() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper$showDisconnectionDialog$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                C124W c124wLIZJ2;
                InterfaceC197421125w interfaceC197421125w = this.a.a.LIZ;
                if (interfaceC197421125w != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w)) != null) {
                    c124wLIZJ2.LJLIL("quit");
                }
                CloudGameDialogHelper cloudGameDialogHelper = this.a;
                CloudGameStartParam cloudGameStartParam = cloudGameDialogHelper.a.LJJJJ;
                if (cloudGameStartParam != null && cloudGameStartParam.LJJJLZIJ != null && cloudGameStartParam != null) {
                    cloudGameStartParam.LJJJLZIJ = null;
                }
                UtilityKotlinExtentionsKt.LJI(300L, false, false, new ALambdaS870S0100000_39(cloudGameDialogHelper, 201));
            }
        }, C826900WPd.LJIIJ(R.string.__res_0x7f1134f1), new ACListenerS111S0300000_39(this, restart, objectRef, 3));
        LJIIL(LJIIJJI);
        objectRef.element = LJIIJJI;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.f.LIZ.LJL("livesdk_cg_no_action_show", MapsKt__MapsKt.emptyMap());
        }
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w2.LJFF()) != null) {
            iXPlayApiForLiveLJFF.hideKeyboard();
        }
        InterfaceC197421125w interfaceC197421125w3 = this.a.LIZ;
        if (interfaceC197421125w3 != null && !interfaceC197421125w3.LJJLIIIJL()) {
            try {
                Dialog dialog = (Dialog) objectRef.element;
                if (dialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo25", "showDisconnectionDialog", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00aa  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, android.app.Dialog] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(android.content.Context r15, java.lang.String r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17) {
        /*
            r14 = this;
            java.lang.String r0 = "reStart"
            r3 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r7 = r15
            if (r7 != 0) goto Lb
            return
        Lb:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            if (r16 == 0) goto Lb2
            java.lang.Integer r6 = kotlin.text.StringsKt.toIntOrNull(r16)
        L16:
            r0 = 2131834021(0x7f1134a5, float:1.930114E38)
            java.lang.String r5 = X.C826900WPd.LJIIJ(r0)
            r0 = 1
            java.lang.Object[] r4 = new java.lang.Object[r0]
            r1 = 0
            if (r6 == 0) goto Laf
            int r0 = r6.intValue()
        L27:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r4[r1] = r0
            r0 = 2131834076(0x7f1134dc, float:1.9301252E38)
            java.lang.String r4 = X.C826900WPd.LJIIJJI(r0, r4)
            if (r6 == 0) goto Laa
            int r1 = r6.intValue()
            r0 = 64
            if (r1 != r0) goto L82
            java.lang.String r1 = "温馨提示"
            java.lang.String r0 = "您的账号在别处登录，请退出或重启"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
        L46:
            java.lang.Object r8 = r0.getFirst()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.getSecond()
            java.lang.String r9 = (java.lang.String) r9
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.business.IHostBusiness r6 = r0.getHostBusiness()
            r0 = 2131834102(0x7f1134f6, float:1.9301305E38)
            java.lang.String r10 = X.C826900WPd.LJIIJ(r0)
            Y.ACListenerS111S0300000_39 r11 = new Y.ACListenerS111S0300000_39
            r0 = 4
            r11.<init>(r14, r3, r2, r0)
            r0 = 2131834027(0x7f1134ab, float:1.9301153E38)
            java.lang.String r12 = X.C826900WPd.LJIIJ(r0)
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper$showOnErrorDialog$2 r13 = new com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper$showOnErrorDialog$2
            r13.<init>(r14)
            android.app.Dialog r0 = r6.LJIIJJI(r7, r8, r9, r10, r11, r12, r13)
            r14.LJIIL(r0)
            r2.element = r0
            if (r0 == 0) goto L81
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r0)
        L81:
            return
        L82:
            int r1 = r6.intValue()
            r0 = 1005(0x3ed, float:1.408E-42)
            if (r1 == r0) goto La3
            int r1 = r6.intValue()
            r0 = 1009(0x3f1, float:1.414E-42)
            if (r1 == r0) goto La3
            int r1 = r6.intValue()
            r0 = 1008(0x3f0, float:1.413E-42)
            if (r1 != r0) goto Laa
            java.lang.String r1 = "游戏崩溃"
            java.lang.String r0 = "游戏出现未知错误，需要重启"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            goto L46
        La3:
            java.lang.String r0 = "服务器连接异常，请先退出游戏，稍后再试"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r0)
            goto L46
        Laa:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r4)
            goto L46
        Laf:
            r0 = 0
            goto L27
        Lb2:
            r6 = 0
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper.LJIJI(android.content.Context, java.lang.String, kotlin.jvm.functions.Function0):void");
    }

    public final void LJIILIIL(Integer num, String str, String str2) throws IllegalAccessException, InstantiationException {
        Context context;
        Double dValueOf;
        Object objNewInstance;
        int iIntValue;
        Object objNewInstance2;
        int iIntValue2;
        int iIntValue3;
        Object objNewInstance3;
        int iIntValue4;
        boolean z;
        Integer numLJJJLIIL;
        boolean z2;
        MutableLiveData<C19545211Sd> mutableLiveData;
        C19545211Sd value;
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (context = interfaceC197421125w.context()) != null) {
            AnonymousClass1258 anonymousClass1258 = this.a;
            Boolean boolLIZIZ = C197367123u.LIZIZ(context, anonymousClass1258.LJJII, anonymousClass1258.LJJIIJ);
            long jLIZIZ = C07WX.LIZIZ(new ALambdaS923S0100000_39(this, 392));
            DownloadProvider downloadProviderLIZ = this.a.LIZ();
            if (downloadProviderLIZ != null && (mutableLiveData = downloadProviderLIZ.n.LIZIZ) != null && (value = mutableLiveData.getValue()) != null) {
                dValueOf = Double.valueOf(value.LJJLIIIJ);
            } else {
                dValueOf = null;
            }
            SharedPreferences sharedPreferencesLIZIZ = Sp.LIZIZ();
            if (Integer.class == String.class) {
                String strLIZLLL = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ, "key_total_launch_count");
                boolean z3 = strLIZLLL instanceof Integer;
                Object obj = strLIZLLL;
                if (!z3) {
                    obj = null;
                }
                objNewInstance = (Integer) obj;
            } else if (Integer.class == Boolean.class) {
                Boolean boolValueOf = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ, "key_total_launch_count", false));
                boolean z4 = boolValueOf instanceof Integer;
                Object obj2 = boolValueOf;
                if (!z4) {
                    obj2 = null;
                }
                objNewInstance = (Integer) obj2;
            } else if (Integer.class == Float.class) {
                Float fValueOf = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ, "key_total_launch_count"));
                boolean z5 = fValueOf instanceof Integer;
                Object obj3 = fValueOf;
                if (!z5) {
                    obj3 = null;
                }
                objNewInstance = (Integer) obj3;
            } else if (Integer.class == Long.class) {
                Long lValueOf = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ, "key_total_launch_count"));
                boolean z6 = lValueOf instanceof Integer;
                Object obj4 = lValueOf;
                if (!z6) {
                    obj4 = null;
                }
                objNewInstance = (Integer) obj4;
            } else if (Integer.class == Integer.class) {
                objNewInstance = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ, "key_total_launch_count"));
            } else if (Set.class.isAssignableFrom(Integer.class)) {
                Set<String> setLJ = C1791230wbW.LJ(sharedPreferencesLIZIZ, "key_total_launch_count", new HashSet());
                boolean z7 = setLJ instanceof Integer;
                Object obj5 = setLJ;
                if (!z7) {
                    obj5 = null;
                }
                objNewInstance = (Integer) obj5;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("return type no support ");
                sb.append(Reflection.getOrCreateKotlinClass(Integer.class));
                C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb));
                objNewInstance = Integer.class.newInstance();
            }
            Integer num2 = (Integer) objNewInstance;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 0;
            }
            SharedPreferences sharedPreferencesLIZIZ2 = Sp.LIZIZ();
            String gameId = this.a.LJJII;
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key_game_id_launch_count_");
            sb2.append(gameId);
            String strRelease = StringBuilderCache.release(sb2);
            if (Integer.class == String.class) {
                String strLIZLLL2 = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ2, strRelease);
                boolean z8 = strLIZLLL2 instanceof Integer;
                Object obj6 = strLIZLLL2;
                if (!z8) {
                    obj6 = null;
                }
                objNewInstance2 = (Integer) obj6;
            } else if (Integer.class == Boolean.class) {
                Boolean boolValueOf2 = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ2, strRelease, false));
                boolean z9 = boolValueOf2 instanceof Integer;
                Object obj7 = boolValueOf2;
                if (!z9) {
                    obj7 = null;
                }
                objNewInstance2 = (Integer) obj7;
            } else if (Integer.class == Float.class) {
                Float fValueOf2 = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ2, strRelease));
                boolean z10 = fValueOf2 instanceof Integer;
                Object obj8 = fValueOf2;
                if (!z10) {
                    obj8 = null;
                }
                objNewInstance2 = (Integer) obj8;
            } else if (Integer.class == Long.class) {
                Long lValueOf2 = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ2, strRelease));
                boolean z11 = lValueOf2 instanceof Integer;
                Object obj9 = lValueOf2;
                if (!z11) {
                    obj9 = null;
                }
                objNewInstance2 = (Integer) obj9;
            } else if (Integer.class == Integer.class) {
                objNewInstance2 = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ2, strRelease));
            } else if (Set.class.isAssignableFrom(Integer.class)) {
                Set<String> setLJ2 = C1791230wbW.LJ(sharedPreferencesLIZIZ2, strRelease, new HashSet());
                boolean z12 = setLJ2 instanceof Integer;
                Object obj10 = setLJ2;
                if (!z12) {
                    obj10 = null;
                }
                objNewInstance2 = (Integer) obj10;
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("return type no support ");
                sb3.append(Reflection.getOrCreateKotlinClass(Integer.class));
                C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb3));
                objNewInstance2 = Integer.class.newInstance();
            }
            Integer num3 = (Integer) objNewInstance2;
            if (num3 != null) {
                iIntValue2 = num3.intValue();
            } else {
                iIntValue2 = 0;
            }
            Integer num4 = this.a.LJJIL;
            if (num4 != null) {
                iIntValue3 = num4.intValue();
            } else {
                iIntValue3 = -1;
            }
            long duration = ((C125C) this.a.LJIIJJI.c.getValue()).getDuration();
            AnonymousClass1258 anonymousClass12582 = this.a;
            boolean z13 = anonymousClass12582.LJJIZ;
            String str3 = anonymousClass12582.LJJJ;
            SharedPreferences sharedPreferencesLIZIZ3 = Sp.LIZIZ();
            if (Integer.class == String.class) {
                String strLIZLLL3 = C1791230wbW.LIZLLL(sharedPreferencesLIZIZ3, "key_sidebar_launch_count");
                boolean z14 = strLIZLLL3 instanceof Integer;
                Object obj11 = strLIZLLL3;
                if (!z14) {
                    obj11 = null;
                }
                objNewInstance3 = (Integer) obj11;
            } else if (Integer.class == Boolean.class) {
                Boolean boolValueOf3 = Boolean.valueOf(C1791230wbW.LJFF(sharedPreferencesLIZIZ3, "key_sidebar_launch_count", false));
                boolean z15 = boolValueOf3 instanceof Integer;
                Object obj12 = boolValueOf3;
                if (!z15) {
                    obj12 = null;
                }
                objNewInstance3 = (Integer) obj12;
            } else if (Integer.class == Float.class) {
                Float fValueOf3 = Float.valueOf(C1791230wbW.LIZ(sharedPreferencesLIZIZ3, "key_sidebar_launch_count"));
                boolean z16 = fValueOf3 instanceof Integer;
                Object obj13 = fValueOf3;
                if (!z16) {
                    obj13 = null;
                }
                objNewInstance3 = (Integer) obj13;
            } else if (Integer.class == Long.class) {
                Long lValueOf3 = Long.valueOf(C1791230wbW.LIZJ(sharedPreferencesLIZIZ3, "key_sidebar_launch_count"));
                boolean z17 = lValueOf3 instanceof Integer;
                Object obj14 = lValueOf3;
                if (!z17) {
                    obj14 = null;
                }
                objNewInstance3 = (Integer) obj14;
            } else if (Integer.class == Integer.class) {
                objNewInstance3 = Integer.valueOf(C1791230wbW.LIZIZ(sharedPreferencesLIZIZ3, "key_sidebar_launch_count"));
            } else if (Set.class.isAssignableFrom(Integer.class)) {
                Set<String> setLJ3 = C1791230wbW.LJ(sharedPreferencesLIZIZ3, "key_sidebar_launch_count", new HashSet());
                boolean z18 = setLJ3 instanceof Integer;
                Object obj15 = setLJ3;
                if (!z18) {
                    obj15 = null;
                }
                objNewInstance3 = (Integer) obj15;
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("return type no support ");
                sb4.append(Reflection.getOrCreateKotlinClass(Integer.class));
                C1EWE.LIZIZ(6, "Sp", StringBuilderCache.release(sb4));
                objNewInstance3 = Integer.class.newInstance();
            }
            Integer num5 = (Integer) objNewInstance3;
            if (num5 != null) {
                iIntValue4 = num5.intValue();
            } else {
                iIntValue4 = 0;
            }
            AnonymousClass1258 anonymousClass12583 = this.a;
            boolean z19 = anonymousClass12583.LJFF.i;
            boolean z20 = anonymousClass12583.LJJIJIL;
            if (anonymousClass12583.LJJIJIIJIL == CloudGameContext.CloudScene.TEAM_PLAY) {
                z = true;
            } else {
                z = false;
            }
            boolean zLJIIJ = anonymousClass12583.LJJI.LJIIJ();
            DownloadProvider downloadProviderLIZ2 = this.a.LIZ();
            if (downloadProviderLIZ2 != null) {
                numLJJJLIIL = downloadProviderLIZ2.LJJJLIIL();
            } else {
                numLJJJLIIL = null;
            }
            HybridCard hybridCard = this.d;
            if (hybridCard != null) {
                HashMap map = new HashMap();
                if (boolLIZIZ != null) {
                    map.put("existDesktopEntrance", Boolean.valueOf(boolLIZIZ.booleanValue()));
                }
                Long lValueOf4 = Long.valueOf(jLIZIZ);
                if (lValueOf4.longValue() >= 0) {
                    map.put("freeStorageSpace", Long.valueOf(lValueOf4.longValue()));
                }
                if (dValueOf != null) {
                    map.put("gamePkgSize", Double.valueOf(dValueOf.doubleValue()));
                }
                if (iIntValue <= 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                map.put("newUser", Boolean.valueOf(z2));
                map.put("launchCount", Integer.valueOf(iIntValue2));
                map.put("historyGameDuration", Integer.valueOf(iIntValue3));
                map.put("currentGameDuration", Long.valueOf(duration));
                map.put("inSideBarExperiment", Boolean.valueOf(z13));
                map.put("enterMethod", str3);
                map.put("sidebarLaunchCount", Integer.valueOf(iIntValue4));
                map.put("receivedFirstFrame", Boolean.valueOf(z19));
                map.put("isPlayTheSameGame", Boolean.valueOf(z20));
                map.put("isTeamPlay", Boolean.valueOf(z));
                if (str != null) {
                    map.put("guideDialogType", str);
                }
                if (num != null) {
                    map.put("feedbackReason", Integer.valueOf(num.intValue()));
                }
                if (str2 != null) {
                    map.put("source", str2);
                }
                if (numLJJJLIIL != null) {
                    map.put("downloadStatus", Integer.valueOf(numLJJJLIIL.intValue()));
                }
                map.put("sidebarRecentUseCheck", Integer.valueOf(zLJIIJ ? 1 : 0));
                hybridCard.sendJsEvent("xplayMatchExitGuide", map);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, android.app.Dialog] */
    public final void LJIIZILJ(final int i2, Context context, final String str, Function0 reStart) {
        C124W c124wLIZJ;
        DialogInterface.OnClickListener onClickListener;
        C124W c124wLIZJ2;
        Intrinsics.checkNotNullParameter(reStart, "reStart");
        if (context == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        String str2 = null;
        if (interfaceC197421125w != null) {
            c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w);
        } else {
            c124wLIZJ = null;
        }
        Triple tripleLIZIZ = CloudGameLaunchCommon.LIZIZ(c124wLIZJ, i2, str);
        String str3 = (String) tripleLIZIZ.getFirst();
        String str4 = (String) tripleLIZIZ.getSecond();
        boolean zBooleanValue = ((Boolean) tripleLIZIZ.getThird()).booleanValue();
        String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134ab);
        DialogInterface.OnClickListener aCListenerS111S0300000_39 = new DialogInterface.OnClickListener() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper$showFailDialog$positiveClick$1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i3) {
                Dialog dialog = objectRef.element;
                if (dialog != null) {
                    this.LJIIJ(dialog);
                }
                UtilityKotlinExtentionsKt.LJI(300L, false, false, new ALambdaS40S1101000_39(this, i2, str, 2));
            }
        };
        if (zBooleanValue) {
            str2 = strLJIIJ;
            onClickListener = aCListenerS111S0300000_39;
            strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f1134f6);
            aCListenerS111S0300000_39 = new ACListenerS111S0300000_39(this, reStart, objectRef, 5);
        } else {
            onClickListener = null;
        }
        ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(context, str3, str4, strLJIIJ, aCListenerS111S0300000_39, str2, onClickListener);
        LJIIL(LJIIJJI);
        objectRef.element = LJIIJJI;
        if (LJIIJJI != 0) {
            C122J.LIZJ(LJIIJJI);
        }
        InterfaceC197421125w interfaceC197421125w2 = this.a.LIZ;
        if (interfaceC197421125w2 != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
            c124wLIZJ2.f.LIZ.LJL("livesdk_cg_launch_fail_show", MapsKt__MapsKt.emptyMap());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, android.app.Dialog] */
    public final void LJIILL(String title, String des, String exitText, final String closeFrom, C1758030vjy c1758030vjy) {
        C19758012Bz c19758012BzLJJJJLI;
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(des, "des");
        Intrinsics.checkNotNullParameter(exitText, "exitText");
        Intrinsics.checkNotNullParameter(closeFrom, "closeFrom");
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (interfaceC197466127p = c19758012BzLJJJJLI.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(context, title, des, c1758030vjy.LIZ, new ACListenerS111S0300000_39((Object) objectRef, (C19693911ug) this, (TeamPlayTeamInfoMessage) c1758030vjy, (Ref.ObjectRef<Dialog>) 2), exitText, new DialogInterface.OnClickListener(this) { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper$showCommonFailDialog$positiveClick$1
                public final /* synthetic */ CloudGameDialogHelper b;

                {
                    this.b = this;
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    Dialog dialog = objectRef.element;
                    if (dialog != null) {
                        this.b.LJIIJ(dialog);
                    }
                    UtilityKotlinExtentionsKt.LJI(300L, false, false, new ALambdaS215S1100000_39(this.b, closeFrom, 23));
                }
            });
            LJIIL(LJIIJJI);
            objectRef.element = LJIIJJI;
            if (LJIIJJI != 0) {
                C122J.LIZJ(LJIIJJI);
            }
        }
    }
}
