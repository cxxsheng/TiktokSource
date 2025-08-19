package com.ss.android.ugc.pendant_base.upload_stroke;

import X.AbstractC1133610fUq;
import X.C1010403qV;
import X.C1126400fJD;
import X.C1126770fJo;
import X.C1126780fJp;
import X.C1126800fJr;
import X.C1126820fJt;
import X.C1127330fKi;
import X.C1129690fOW;
import X.C1129790fOg;
import X.C1132830fTa;
import X.C1132900fTh;
import X.C1132930fTk;
import X.C1132940fTl;
import X.C1132970fTo;
import X.C1132990fTq;
import X.C1133010fTs;
import X.C1133020fTt;
import X.C1133650fUu;
import X.C1133700fUz;
import X.C1134100fVd;
import X.C1134430fWA;
import X.C1134750fWg;
import X.C1135460fXp;
import X.C1138670fd0;
import X.C1139710feg;
import X.C817760Vvn;
import X.C968290bCC;
import X.InterfaceC1126420fJF;
import X.InterfaceC1126510fJO;
import X.InterfaceC1126790fJq;
import X.InterfaceC1128660fMr;
import X.InterfaceC1128920fNH;
import X.InterfaceC1131880fS3;
import X.InterfaceC1132230fSc;
import X.InterfaceC1690430tyw;
import X.InterfaceC1690730tzQ;
import Y.AActionS588S0100000_25;
import Y.ACallableS412S0100000_25;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S0400000_25;
import kotlin.jvm.internal.ALambdaS169S0101000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.ALambdaS6S1410000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class UploadStrokeTaskComponent extends AbstractC1133610fUq implements InterfaceC1690730tzQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f14071m = 0;
    public C1134100fVd c;
    public Disposable d;
    public int e;
    public boolean f;
    public volatile int g;
    public boolean h;
    public boolean i;
    public int j;
    public boolean k;
    public boolean l;

    @Override // X.InterfaceC1690730tzQ
    public final boolean LLLLLZL() {
        return this.f;
    }

    @Override // X.InterfaceC1690730tzQ
    public final String LJJLI() {
        C968290bCC c968290bCCLIZIZ;
        C1134100fVd c1134100fVd = this.c;
        if (c1134100fVd != null && (c968290bCCLIZIZ = c1134100fVd.LIZIZ()) != null) {
            return c968290bCCLIZIZ.LIZ();
        }
        return null;
    }

    public final void LLIFFJFJJ() {
        ALog.i("UploadStrokeTask", "onFinishTask");
        this.h = false;
        this.i = false;
        this.c = null;
        this.e = 0;
    }

    @Override // X.InterfaceC1690730tzQ
    public final String LLJILJILJ() {
        C968290bCC c968290bCCLIZIZ;
        C1134100fVd c1134100fVd = this.c;
        if (c1134100fVd != null && (c968290bCCLIZIZ = c1134100fVd.LIZIZ()) != null) {
            return c968290bCCLIZIZ.LIZIZ();
        }
        return null;
    }

    @Override // X.InterfaceC1690730tzQ
    public final void LLLLZI() {
        this.i = true;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("newer_swipe_up_layer_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent", "com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent", "setNewUserGuideHasShowed", "()V", "0");
    }

    @Override // X.InterfaceC1690730tzQ
    public final boolean LJJJJZI() {
        Integer numLIZ;
        String strLJI;
        C1134100fVd c1134100fVd = this.c;
        if (c1134100fVd == null || (numLIZ = c1134100fVd.LIZ()) == null || numLIZ.intValue() != 0) {
            return false;
        }
        C1134100fVd c1134100fVd2 = this.c;
        if (c1134100fVd2 != null) {
            strLJI = c1134100fVd2.LJI();
        } else {
            strLJI = null;
        }
        if (!Intrinsics.areEqual(strLJI, "new_user_swipe_up_task")) {
            return false;
        }
        return true;
    }

    public final void LLLFF() {
        InterfaceC1126510fJO topView;
        InterfaceC1128660fMr interfaceC1128660fMr;
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) this.a.query(InterfaceC1126420fJF.class);
        if (interfaceC1126420fJF != null) {
            topView = interfaceC1126420fJF.getTopView();
        } else {
            topView = null;
        }
        if (topView instanceof InterfaceC1128660fMr) {
            interfaceC1128660fMr = (InterfaceC1128660fMr) topView;
        } else {
            interfaceC1128660fMr = null;
        }
        C1129690fOW c1129690fOW = new C1129690fOW(0);
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f116b3c);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        C1129790fOg c1129790fOg = new C1129790fOg(true, true, null, strLJFF, c1129690fOW, null, 153);
        if (interfaceC1128660fMr != null) {
            interfaceC1128660fMr.LLIFFJFJJ(c1129790fOg, null);
        }
    }

    public final void LLLIIL() {
        String strLJI;
        IVideoPendant iVideoPendantLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start upload task, taskKey=");
        C1134100fVd c1134100fVd = this.c;
        if (c1134100fVd != null) {
            strLJI = c1134100fVd.LJI();
        } else {
            strLJI = null;
        }
        sb.append(strLJI);
        ALog.i("UploadStrokeTask", StringBuilderCache.release(sb));
        this.h = true;
        this.f = true;
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.stopPendantCount();
        }
    }

    @Override // X.InterfaceC1690730tzQ
    public final void onScrollStateChanged(int i) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS169S0101000_25(i, this, 9));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadStrokeTaskComponent(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        IAccountService iAccountServiceLIZLLL = AccountService.LIZLLL();
        if (iAccountServiceLIZLLL != null) {
            iAccountServiceLIZLLL.addLoginOrLogoutListener(new IAccountService.ILoginOrLogoutListener() { // from class: com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent.1
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final /* synthetic */ AccountListenerParam getListenerParam() {
                    return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final String getListenerTag() {
                    return "UploadStrokeTaskComponent";
                }

                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
                public final void onAccountResult(int i, boolean z, int i2, User user) {
                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS856S0100000_25(UploadStrokeTaskComponent.this, 480));
                }
            });
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1134100fVd c1134100fVdLJJIIZI;
        int iIntValue;
        boolean z;
        InterfaceC1690430tyw interfaceC1690430tyw;
        Integer numLIZ;
        if (c1133650fUu != null) {
            c1134100fVdLJJIIZI = c1133650fUu.LJJIIZI();
        } else {
            c1134100fVdLJJIIZI = null;
        }
        this.c = c1134100fVdLJJIIZI;
        if (c1134100fVdLJJIIZI != null && (numLIZ = c1134100fVdLJJIIZI.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = this.j;
        }
        this.j = iIntValue;
        WeakReference<InterfaceC1690430tyw> weakReference = C1135460fXp.LIZ;
        if (weakReference != null && (interfaceC1690430tyw = weakReference.get()) != null && interfaceC1690430tyw.LJII()) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJJJJZI = LJJJJZI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowSwipeUp:");
        sb.append(z);
        sb.append(" canShowNewUserGuide:");
        sb.append(zLJJJJZI);
        ALog.i("UploadStrokeTask", StringBuilderCache.release(sb));
        if (!z || !zLJJJJZI) {
            Task.callInBackground(new ACallableS412S0100000_25(this, 38));
        }
    }

    @Override // X.InterfaceC1690730tzQ
    public final void LLLILZJ(String enterFrom) {
        Boolean boolValueOf;
        final Long lLJFF;
        final String str;
        final String curShowScene;
        long jLongValue;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (this.h || this.i) {
            Disposable disposable = this.d;
            if (disposable != null && !disposable.isDisposed()) {
                return;
            }
            IPendantConfig iPendantConfig = (IPendantConfig) ServiceManagerExt.getOrNull(IPendantConfig.class);
            final String strLJI = null;
            C1132990fTq c1132990fTqLIZLLL = null;
            if (iPendantConfig != null) {
                boolValueOf = Boolean.valueOf(iPendantConfig.isPendantFold());
            } else {
                boolValueOf = null;
            }
            InterfaceC1131880fS3 interfaceC1131880fS3 = (InterfaceC1131880fS3) GoldPendantService.INSTANCE.query(InterfaceC1131880fS3.class);
            if (interfaceC1131880fS3 != null && interfaceC1131880fS3.LLL() != null) {
                return;
            }
            if (this.l && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                ALog.i("UploadStrokeTask", "isPendantFold == true, return");
                return;
            }
            if (this.e >= 5) {
                ALog.i("UploadStrokeTask", "request fail times reach max times, change to counting status");
                C1134100fVd c1134100fVd = this.c;
                if (c1134100fVd != null) {
                    c1132990fTqLIZLLL = c1134100fVd.LIZLLL();
                }
                LJJLJ(c1132990fTqLIZLLL, new ALambdaS856S0100000_25(this, 481));
                return;
            }
            if (this.i && !this.k) {
                this.k = true;
                TrackerAttributionWrapper.mobClickHelperOnEventV3("newer_swipe_up_layer_click", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent", "com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent", "notifySlideFinish", "(Ljava/lang/String;)V", "0");
            }
            C1134100fVd c1134100fVd2 = this.c;
            if (c1134100fVd2 != null) {
                lLJFF = c1134100fVd2.LJFF();
            } else {
                lLJFF = null;
            }
            C1134100fVd c1134100fVd3 = this.c;
            if (c1134100fVd3 != null) {
                strLJI = c1134100fVd3.LJI();
            }
            if (this.i) {
                str = "mask";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            InterfaceC1128920fNH interfaceC1128920fNH = (InterfaceC1128920fNH) this.a.query(InterfaceC1128920fNH.class);
            String str2 = "";
            if (interfaceC1128920fNH == null || (curShowScene = interfaceC1128920fNH.getCurShowScene()) == null) {
                curShowScene = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request doneSwipeTask, enterfrom:");
            sb.append(enterFrom);
            sb.append(" taskId=");
            sb.append(lLJFF);
            sb.append(" taskKey=");
            sb.append(strLJI);
            sb.append(" reqFrom=");
            sb.append(str);
            sb.append(" pendantShowScene=");
            sb.append(curShowScene);
            ALog.i("UploadStrokeTask", StringBuilderCache.release(sb));
            JsonObject jsonObject = new JsonObject();
            if (lLJFF != null) {
                jLongValue = lLJFF.longValue();
            } else {
                jLongValue = 0;
            }
            jsonObject.addProperty("task_id", Long.valueOf(jLongValue));
            if (strLJI != null) {
                str2 = strLJI;
            }
            jsonObject.addProperty("task_key", str2);
            jsonObject.addProperty("req_from", str);
            jsonObject.addProperty("pendant_show_scene", curShowScene);
            C1134430fWA.LIZ.getClass();
            if (C1134430fWA.LJIILLIIL.get()) {
                return;
            }
            this.d = C1138670fd0.LIZ.doneSwipeTask(jsonObject).doFinally(new AActionS588S0100000_25(this, 1)).subscribe(new AConsumerS112S0100000_25((Function1) new Function1<C1139710feg<C1133700fUz>, Unit>() { // from class: com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent$notifySlideFinish$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1139710feg<C1133700fUz> c1139710feg) throws Throwable {
                    C1132990fTq c1132990fTqLIZLLL2;
                    String strLIZLLL;
                    C1133700fUz c1133700fUzLIZ;
                    C1134750fWg c1134750fWgLIZIZ;
                    C1139710feg<C1133700fUz> c1139710feg2 = c1139710feg;
                    if (c1139710feg2.LIZLLL()) {
                        C1134100fVd c1134100fVd4 = this.this$0.c;
                        if (c1134100fVd4 != null) {
                            c1132990fTqLIZLLL2 = c1134100fVd4.LIZLLL();
                        } else {
                            c1132990fTqLIZLLL2 = null;
                        }
                        UploadStrokeTaskComponent.LJJLJ(c1132990fTqLIZLLL2, new ALambdaS550S0200000_25(this.this$0, (UploadStrokeTaskComponent) c1139710feg2, (C1139710feg<C1133700fUz>) 95));
                        if (Intrinsics.areEqual(str, "mask") && (c1133700fUzLIZ = c1139710feg2.LIZ()) != null && (c1134750fWgLIZIZ = c1133700fUzLIZ.LIZIZ()) != null) {
                            InterfaceC1126790fJq.LIZ.getClass();
                            InterfaceC1126790fJq interfaceC1126790fJqLIZ = C1126800fJr.LIZ();
                            if (interfaceC1126790fJqLIZ != null) {
                                ((C1126770fJo) interfaceC1126790fJqLIZ).LIZJ(null, new C1126780fJp(null, new C1126820fJt(c1134750fWgLIZIZ.LIZ(), null, null, 52, 52, 30), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(c1134750fWgLIZIZ.LIZJ(), "#FFFFFF", true, null, 20.0f, null)), null, null, null, null, false, null, null, 254), new C1132900fTh(CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(c1134750fWgLIZIZ.LIZIZ(), "#FFFFFF", false, null, 14.0f, null)), null, null, null, null, false, null, null, 254), 2, 6, 1923));
                            }
                        }
                        C1133700fUz c1133700fUzLIZ2 = c1139710feg2.LIZ();
                        if (c1133700fUzLIZ2 != null && (strLIZLLL = c1133700fUzLIZ2.LIZLLL()) != null && strLIZLLL.length() > 0) {
                            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                            Activity topActivity = ActivityStack.getTopActivity();
                            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                            DuxToastV2.makeShowSystemToast$default(duxToastV2, topActivity, strLIZLLL, null, null, 0, false, null, false, 252, null);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doneSwipeTask success, taskId=");
                        sb2.append(lLJFF);
                        sb2.append(" taskKey=");
                        sb2.append(strLJI);
                        sb2.append(" reqFrom=");
                        sb2.append(str);
                        sb2.append(" pendantShowScene=");
                        sb2.append(curShowScene);
                        ALog.i("UploadStrokeTask", StringBuilderCache.release(sb2));
                        this.this$0.e = 0;
                    } else {
                        this.this$0.LLLFF();
                        this.this$0.e++;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("doneSwipeTask fail: errorNumber=");
                        sb3.append(c1139710feg2.LIZIZ());
                        sb3.append(" errorMsg=");
                        sb3.append(c1139710feg2.LIZJ());
                        ALog.i("UploadStrokeTask", StringBuilderCache.release(sb3));
                    }
                    return Unit.INSTANCE;
                }
            }, 169), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 326), 169));
        }
    }

    public static void LJJLJ(C1132990fTq c1132990fTq, final Function0 function0) {
        String str;
        if (c1132990fTq != null) {
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
            String str2 = null;
            NormalizedExtendData normalizedExtendDataLJI = C1132830fTa.LJI(c1132990fTq, null, true);
            C1127330fKi c1127330fKiLJ = C1132830fTa.LJ(c1132990fTq, null, true);
            if (interfaceC1132230fSc != null) {
                if (c1127330fKiLJ != null) {
                    str = c1127330fKiLJ.LIZIZ;
                } else {
                    str = null;
                }
                interfaceC1132230fSc.LJIJI(str);
                if (normalizedExtendDataLJI != null) {
                    str2 = normalizedExtendDataLJI.LIZIZ;
                }
                interfaceC1132230fSc.LLI(str2, new C1010403qV() { // from class: X.0fWv
                    @Override // X.C1010403qV, X.InterfaceC1133320fUN
                    public final void onFailed() {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        ALog.i("UploadStrokeTask", "hideExtend onFailed");
                    }

                    @Override // X.C1010403qV, X.InterfaceC1133320fUN
                    public final void LIZJ(boolean z) {
                        Function0<Unit> function02 = function0;
                        if (function02 != null) {
                            function02.invoke();
                        }
                        ALog.i("UploadStrokeTask", "hideExtend onFailed");
                    }
                });
            }
        }
    }

    public final void LLLLJ(final C1132990fTq c1132990fTq, final String str, final Function0<Unit> function0) {
        C1132970fTo c1132970fToLJFF;
        C1133010fTs c1133010fTsLJI;
        C1133020fTt c1133020fTtLJ;
        C1132930fTk c1132930fTkLJIIIIZZ;
        C1132900fTh c1132900fThLIZJ;
        CharSequence charSequenceLIZIZ;
        try {
            C1134430fWA.LIZ.getClass();
            C1134430fWA.LJ = c1132990fTq;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("try Show Guide, enterFrom:");
            sb.append(str);
            ALog.i("UploadStrokeTask", StringBuilderCache.release(sb));
            if (c1132990fTq != null) {
                final NormalizedExtendData normalizedExtendDataLIZ = C1132830fTa.LIZ(c1132990fTq, null, 5);
                boolean z = false;
                if (normalizedExtendDataLIZ == null) {
                    normalizedExtendDataLIZ = null;
                } else {
                    normalizedExtendDataLIZ.LJFF = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vv_guide_round", String.valueOf(this.j)), TuplesKt.to("vv_guide_status", "reward"));
                }
                final NormalizedExtendData normalizedExtendDataLJI = C1132830fTa.LJI(c1132990fTq, null, true);
                if (normalizedExtendDataLJI != null) {
                    normalizedExtendDataLJI.LJFF = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vv_guide_round", String.valueOf(this.j)), TuplesKt.to("vv_guide_status", "guide"));
                } else {
                    normalizedExtendDataLJI = null;
                }
                if (!c1132990fTq.LJIIIZ() || (c1132970fToLJFF = c1132990fTq.LJFF()) == null || (c1133010fTsLJI = c1132970fToLJFF.LJI()) == null || (c1133020fTtLJ = c1133010fTsLJI.LJ()) == null || (c1132930fTkLJIIIIZZ = c1133020fTtLJ.LJIIIIZZ()) == null || (c1132900fThLIZJ = C1132830fTa.LIZJ(c1132930fTkLJIIIIZZ, true)) == null || (charSequenceLIZIZ = c1132900fThLIZJ.LIZIZ()) == null || charSequenceLIZIZ.length() == 0) {
                    z = true;
                }
                final boolean z2 = !z;
                MapModeKtxKt.runOnUiThread(this, 0L, new Function0<Unit>() { // from class: com.ss.android.ugc.pendant_base.upload_stroke.UploadStrokeTaskComponent$tryShowGuide$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        try {
                            UploadStrokeTaskComponent uploadStrokeTaskComponent = this.this$0;
                            C1132990fTq c1132990fTq2 = c1132990fTq;
                            uploadStrokeTaskComponent.getClass();
                            Boolean boolValueOf = null;
                            UploadStrokeTaskComponent.LJJLJ(c1132990fTq2, null);
                            IPendantConfig iPendantConfig = (IPendantConfig) ServiceManagerExt.getOrNull(IPendantConfig.class);
                            if (iPendantConfig != null) {
                                boolValueOf = Boolean.valueOf(iPendantConfig.isPendantFold());
                            }
                            this.this$0.l = Intrinsics.areEqual(boolValueOf, Boolean.TRUE);
                            UploadStrokeTaskComponent uploadStrokeTaskComponent2 = this.this$0;
                            C1132990fTq c1132990fTq3 = c1132990fTq;
                            NormalizedExtendData normalizedExtendData = normalizedExtendDataLIZ;
                            boolean z3 = z2;
                            String str2 = str;
                            ALambdaS144S0400000_25 aLambdaS144S0400000_25 = new ALambdaS144S0400000_25(uploadStrokeTaskComponent2, (UploadStrokeTaskComponent) c1132990fTq3, (C1132990fTq) normalizedExtendDataLJI, (NormalizedExtendData) function0, (Function0<Unit>) 9);
                            uploadStrokeTaskComponent2.getClass();
                            MapModeKtxKt.runOnUiThread(uploadStrokeTaskComponent2, 0L, new ALambdaS6S1410000_25(c1132990fTq3, (C1132990fTq) normalizedExtendData, (NormalizedExtendData) uploadStrokeTaskComponent2, (UploadStrokeTaskComponent) z3, (boolean) str2, (String) aLambdaS144S0400000_25, (Function0<Unit>) 1));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.upl26.UploadStrokeTaskComponent$tryShowGuide$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("try hideCapsule and showExtend error, error: ");
                            sb2.append(e.getMessage());
                            ALog.e("UploadStrokeTask", StringBuilderCache.release(sb2));
                        }
                        return Unit.INSTANCE;
                    }
                });
                UploadStrokeTaskComponent uploadStrokeTaskComponent = this;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.upl26.upl27", "trsgu", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tryShowGuide error: ");
            sb2.append(e.getMessage());
            ALog.e("UploadStrokeTask", StringBuilderCache.release(sb2));
        }
    }
}
