package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0X8P;
import X.C0X9C;
import X.C0XAI;
import X.C0XAQ;
import X.C1245604nL;
import X.C19818112Zc;
import X.C398430Fd0;
import X.C830570WbM;
import X.C847920X7z;
import X.C848300X9l;
import X.C855850Xb2;
import X.C925940a5t;
import X.InterfaceC2232808iB;
import X.InterfaceC830620WbR;
import Y.AConsumerS107S0100000_20;
import android.graphics.RectF;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.features.IDanmakuFilterRegister;
import com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuDiggResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuDislikeResp;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DeleteDanmakuUserType;
import com.ss.android.ugc.aweme.feed.danmaku.utils.CommercializeTrack;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.danmaku.viewmodel.DanOutInteractiveVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes14.dex */
public final class ClickDanmakuCompat implements View.OnTouchListener, IDanmakuController {
    public final Function0<C0XAI> a;
    public final FragmentActivity b;
    public final Fragment c;
    public final View d;
    public final View e;
    public final IDanmakuPlayer f;
    public final String g;
    public final Set<String> h;
    public final Set<CharSequence> i;
    public final Set<String> j;
    public final Set<CharSequence> k;
    public C0XAQ l;

    /* renamed from: m, reason: collision with root package name */
    public final RectF f9837m;
    public final RectF n;
    public boolean o;

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController
    public final String LIZ() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController
    public final FragmentActivity getActivity() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController
    public final View getAnchor() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController
    public final C0XAI LIZIZ() {
        return this.a.invoke();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController
    public final View getContainer() {
        Object parent = this.e.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        return (View) parent;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController
    public final DanOutInteractiveVM LIZLLL() {
        Fragment fragmentLJJLIL;
        C0XAI c0xaiInvoke = this.a.invoke();
        if (c0xaiInvoke == null || (fragmentLJJLIL = c0xaiInvoke.LJJLIL()) == null || !fragmentLJJLIL.isAdded()) {
            return null;
        }
        return (DanOutInteractiveVM) ViewModelProviders.of(fragmentLJJLIL).get(DanOutInteractiveVM.class);
    }

    public final void LJFF(C0XAQ c0xaq) {
        Aweme aweme;
        String aid;
        VideoHighLightIds videoHighLightIdsLIZ;
        String highlightAuthToken;
        C0XAI c0xaiInvoke = this.a.invoke();
        if (c0xaiInvoke != null && (aweme = c0xaiInvoke.getAweme()) != null && (aid = aweme.getAid()) != null) {
            String strLIZ = c0xaq.LIZ();
            int iLIZ = C848300X9l.LIZ(c0xaiInvoke.getAweme());
            Aweme aweme2 = c0xaiInvoke.getAweme();
            String highlightItemId = null;
            if (aweme2 != null) {
                videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme2);
                if (videoHighLightIdsLIZ != null) {
                    aid = videoHighLightIdsLIZ.getParentAid();
                }
            } else {
                videoHighLightIdsLIZ = null;
            }
            c0xaq.LJ(true);
            this.f.invoke(Reflection.getOrCreateKotlinClass(IDanmakuUserInteract.class), AFLambdaS378S0000000_20.get$arr$(117));
            DanmakuApi.LIZ.getClass();
            DanmakuApi danmakuApiLIZ = C398430Fd0.LIZ();
            String eventType = c0xaiInvoke.getEventType();
            String previousPage = c0xaiInvoke.getPreviousPage();
            if (videoHighLightIdsLIZ != null) {
                highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
                highlightAuthToken = videoHighLightIdsLIZ.getHighlightAuthToken();
            } else {
                highlightAuthToken = null;
            }
            Single<DanmakuDiggResp> singleSubscribeOn = danmakuApiLIZ.diggDanmaku(aid, strLIZ, 1, eventType, previousPage, iLIZ, highlightItemId, highlightAuthToken).subscribeOn(Schedulers.io());
            C925940a5t c925940a5t = Functions.LIZLLL;
            singleSubscribeOn.subscribe(c925940a5t, c925940a5t);
            if (c0xaq.LIZJ()) {
                CommercializeTrack.LJ(c0xaiInvoke.getAweme(), c0xaq.LIZ(), CommercializeTrack.DanmakuPosition.VIDEO);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuController
    public final void LIZJ(IDanmakuController.Command command, InterfaceC830620WbR data) {
        C847920X7z c847920X7z;
        DeleteDanmakuUserType deleteDanmakuUserType;
        String aid;
        VideoHighLightIds videoHighLightIdsLIZ;
        String highlightItemId;
        final Aweme aweme;
        String authorUid;
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(data, "data");
        String highlightAuthToken = null;
        if ((data instanceof C847920X7z) && (c847920X7z = (C847920X7z) data) != null) {
            boolean z = true;
            switch (C830570WbM.LIZ[command.ordinal()]) {
                case 1:
                    C0XAQ c0xaq = c847920X7z.LIZ;
                    C0XAI c0xaiInvoke = this.a.invoke();
                    if (c0xaiInvoke != null) {
                        this.f.currentDataSource().deleteDanmaku(c0xaq);
                        if (c0xaq.LIZLLL()) {
                            deleteDanmakuUserType = DeleteDanmakuUserType.DanmakuAuthor;
                        } else {
                            deleteDanmakuUserType = DeleteDanmakuUserType.VideoAuthor;
                        }
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.b), null, null, new ClickDanmakuCompat$executeDeleteCommand$1(c0xaq, deleteDanmakuUserType, this, c0xaiInvoke, null), 3, null);
                        if (c0xaiInvoke.modelType() == 0) {
                            C855850Xb2 c855850Xb2 = C855850Xb2.LIZ;
                            FragmentActivity fragmentActivity = this.b;
                            Aweme aweme2 = c0xaiInvoke.getAweme();
                            c855850Xb2.getClass();
                            C855850Xb2.LIZJ(fragmentActivity, aweme2);
                            return;
                        }
                        return;
                    }
                    return;
                case 2:
                    LJFF(c847920X7z.LIZ);
                    return;
                case 3:
                    C0XAQ c0xaq2 = c847920X7z.LIZ;
                    C0XAI c0xaiInvoke2 = this.a.invoke();
                    if (c0xaiInvoke2 != null) {
                        c0xaq2.LJ(false);
                        Aweme aweme3 = c0xaiInvoke2.getAweme();
                        if (aweme3 != null && (aid = aweme3.getAid()) != null) {
                            String strLIZ = c0xaq2.LIZ();
                            int iLIZ = C848300X9l.LIZ(c0xaiInvoke2.getAweme());
                            Aweme aweme4 = c0xaiInvoke2.getAweme();
                            if (aweme4 != null) {
                                videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme4);
                                if (videoHighLightIdsLIZ != null) {
                                    aid = videoHighLightIdsLIZ.getParentAid();
                                }
                            } else {
                                videoHighLightIdsLIZ = null;
                            }
                            c0xaq2.LJ(false);
                            this.f.invoke(Reflection.getOrCreateKotlinClass(IDanmakuUserInteract.class), AFLambdaS378S0000000_20.get$arr$(116));
                            DanmakuApi.LIZ.getClass();
                            DanmakuApi danmakuApiLIZ = C398430Fd0.LIZ();
                            String eventType = c0xaiInvoke2.getEventType();
                            String previousPage = c0xaiInvoke2.getPreviousPage();
                            if (previousPage == null) {
                                previousPage = "";
                            }
                            if (videoHighLightIdsLIZ != null) {
                                highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
                                highlightAuthToken = videoHighLightIdsLIZ.getHighlightAuthToken();
                            } else {
                                highlightItemId = null;
                            }
                            danmakuApiLIZ.diggDanmaku(aid, strLIZ, 0, eventType, previousPage, iLIZ, highlightItemId, highlightAuthToken).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(c0xaiInvoke2, 145), 23), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(c0xaiInvoke2, 146), 23));
                            if (c0xaq2.LIZJ()) {
                                CommercializeTrack.LIZ(c0xaiInvoke2.getAweme(), c0xaq2.LIZ(), CommercializeTrack.DanmakuPosition.VIDEO);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                case 4:
                    this.f.invoke(Reflection.getOrCreateKotlinClass(IDanmakuUserInteract.class), new ALambdaS904S0100000_20(c847920X7z.LIZ, 148));
                    return;
                case 5:
                    this.f.invoke(Reflection.getOrCreateKotlinClass(IDanmakuUserInteract.class), new ALambdaS904S0100000_20(c847920X7z.LIZ, 150));
                    return;
                case 6:
                    final C0XAQ c0xaq3 = c847920X7z.LIZ;
                    final C0XAI c0xaiInvoke3 = this.a.invoke();
                    if (c0xaiInvoke3 != null && (aweme = c0xaiInvoke3.getAweme()) != null) {
                        final int pageType = c0xaiInvoke3.getPageType();
                        if (c0xaiInvoke3.isLandScape() && c0xaiInvoke3.isPlaying()) {
                            c0xaiInvoke3.LJIIIZ();
                            this.o = true;
                        }
                        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                        InterfaceC2232808iB interfaceC2232808iBN = iDanmakuServiceLIZ.N(C0X8P.LIZ(aweme, new Function1<C0X9C, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeReplyCommand$inputFragment$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
                            /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
                            @Override // kotlin.jvm.functions.Function1
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C0X9C r7) {
                                /*
                                    r6 = this;
                                    X.0X9C r7 = (X.C0X9C) r7
                                    java.lang.String r0 = "$this$builder"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                    X.0XAI r0 = r2
                                    r4 = 0
                                    if (r0 == 0) goto L90
                                    java.lang.String r0 = r0.getEventType()
                                L10:
                                    r7.LJIILL = r0
                                    com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4
                                    com.ss.ugc.aweme.DanmakuControlStruct r1 = r0.danmakuControl
                                    r3 = 1
                                    if (r1 == 0) goto L54
                                    boolean r0 = r1.isPostDenied
                                    if (r0 != r3) goto L54
                                L1d:
                                    java.lang.String r0 = r1.postDeniedReason
                                    if (r0 != 0) goto L23
                                L21:
                                    java.lang.String r0 = "当前视频禁止发送弹幕"
                                L23:
                                    r7.LIZ(r0, r0)
                                L26:
                                    X.0XAI r0 = r2
                                    boolean r0 = r0.isLandScape()
                                    if (r0 == 0) goto L2f
                                    r3 = 2
                                L2f:
                                    r7.LIZJ = r3
                                    kotlin.jvm.internal.ALambdaS545S0200000_20 r3 = new kotlin.jvm.internal.ALambdaS545S0200000_20
                                    com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat r2 = r6
                                    X.0XAI r1 = r2
                                    r0 = 57
                                    r3.<init>(r2, r1, r0)
                                    r7.LJIIJJI = r3
                                    X.0X9b r2 = new X.0X9b
                                    X.0XAQ r0 = r5
                                    java.lang.String r1 = r0.LIZ()
                                    X.0XAQ r0 = r5
                                    boolean r0 = r0.LIZJ()
                                    r2.<init>(r1, r0)
                                    r7.LJIJJ = r2
                                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                    return r0
                                L54:
                                    r0 = 0
                                    r5 = 2
                                    if (r0 == 0) goto L5b
                                    if (r1 == 0) goto L21
                                    goto L1d
                                L5b:
                                    X.0XAQ r0 = r5
                                    java.lang.CharSequence r2 = r0.getText()
                                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                    java.lang.String r0 = "回复“"
                                    r1.append(r0)
                                    r1.append(r2)
                                    r0 = 8221(0x201d, float:1.152E-41)
                                    r1.append(r0)
                                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                    r0 = 14
                                    float r1 = (float) r0
                                    android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
                                    android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
                                    float r0 = android.util.TypedValue.applyDimension(r5, r1, r0)
                                    int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
                                    java.lang.CharSequence r0 = com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper.LJFF(r2, r0, r4)
                                    r7.LJ = r0
                                    goto L26
                                L90:
                                    r0 = r4
                                    goto L10
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat$executeReplyCommand$inputFragment$1.invoke(java.lang.Object):java.lang.Object");
                            }
                        }));
                        IDanmakuService iDanmakuServiceLIZ2 = DanmakuService.LIZ();
                        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ2, "getService(...)");
                        iDanmakuServiceLIZ2.Z(interfaceC2232808iBN, c0xaiInvoke3.LJJLIL());
                        if (c0xaq3.LIZJ()) {
                            String strLIZ2 = c0xaq3.LIZ();
                            C19818112Zc c19818112ZcOnAdEventWithRefer = AdLogService.LJI().onAdEventWithRefer("draw_ad", "reply_button_click", AwemeRawAdExtensions.LIZIZ(aweme), "barrage");
                            c19818112ZcOnAdEventWithRefer.LIZJ(strLIZ2, "barrage_id");
                            c19818112ZcOnAdEventWithRefer.LJIIIZ();
                            return;
                        }
                        return;
                    }
                    return;
                case 7:
                    C0XAQ c0xaq4 = c847920X7z.LIZ;
                    c0xaq4.LIZJ.setDislikeType(1);
                    this.j.add(c0xaq4.LIZ());
                    this.k.add(c0xaq4.getText());
                    this.f.invoke(Reflection.getOrCreateKotlinClass(IDanmakuFilterRegister.class), new ALambdaS904S0100000_20(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                    DanmakuStruct danmakuStruct = c0xaq4.LIZJ;
                    if (danmakuStruct.getDiggType() == 1) {
                        danmakuStruct.setDiggType(0);
                    }
                    C0XAI c0xaiInvoke4 = this.a.invoke();
                    if (c0xaiInvoke4 != null) {
                        LJ(c0xaiInvoke4, c0xaq4, 1);
                        String str = C1245604nL.LIZLLL;
                        C1245604nL.LIZLLL = danmakuStruct.getText();
                        Aweme aweme5 = c0xaiInvoke4.getAweme();
                        if (aweme5 != null) {
                            authorUid = aweme5.getAuthorUid();
                        } else {
                            authorUid = null;
                        }
                        String eventType2 = c0xaiInvoke4.getEventType();
                        Aweme aweme6 = c0xaiInvoke4.getAweme();
                        if (aweme6 != null) {
                            highlightAuthToken = aweme6.getAid();
                        }
                        TrackUtils.LIZIZ(authorUid, true, c0xaiInvoke4.isLandScape(), eventType2, highlightAuthToken, c0xaq4.LIZ(), danmakuStruct.getUserId(), "bubble");
                        if (c0xaq4.LIZJ()) {
                            CommercializeTrack.LIZLLL(c0xaiInvoke4.getAweme(), c0xaq4.LIZ(), CommercializeTrack.DanmakuPosition.VIDEO);
                        }
                        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.c), null, null, new ClickDanmakuCompat$showDislikeNotice$1(this, c0xaiInvoke4, c0xaq4, str, null), 3, null);
                        return;
                    }
                    return;
                case 8:
                    C0XAI c0xaiInvoke5 = this.a.invoke();
                    if (c0xaiInvoke5 != null) {
                        boolean zIsPad = IPadCommonServiceDelegate.INSTANCE.isPad();
                        if ((c0xaiInvoke5.modelType() == 0 || c0xaiInvoke5.modelType() == 1) && c0xaiInvoke5.isPlaying() && !zIsPad) {
                            this.o = true;
                            c0xaiInvoke5.LJIIIZ();
                            return;
                        }
                        return;
                    }
                    return;
                case 9:
                    C0XAI c0xaiInvoke6 = this.a.invoke();
                    if (c0xaiInvoke6 != null) {
                        boolean zIsPad2 = IPadCommonServiceDelegate.INSTANCE.isPad();
                        if (c0xaiInvoke6.modelType() != 0 && c0xaiInvoke6.modelType() != 1) {
                            z = false;
                        }
                        if (this.o && z && !zIsPad2) {
                            c0xaiInvoke6.tryResumePlay();
                            this.o = false;
                            return;
                        }
                        return;
                    }
                    return;
                case 10:
                    C0XAQ c0xaq5 = c847920X7z.LIZ;
                    this.h.add(c0xaq5.LIZ());
                    this.i.add(c0xaq5.getText());
                    this.f.invoke(Reflection.getOrCreateKotlinClass(IDanmakuFilterRegister.class), new ALambdaS904S0100000_20(this, 149));
                    return;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a0  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r27, android.view.MotionEvent r28) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    public static void LJ(C0XAI c0xai, C0XAQ c0xaq, int i) {
        String aid;
        VideoHighLightIds videoHighLightIdsLIZ;
        Aweme aweme = c0xai.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            String strLIZ = c0xaq.LIZ();
            Aweme aweme2 = c0xai.getAweme();
            if (aweme2 != null && (videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme2)) != null) {
                aid = videoHighLightIdsLIZ.getParentAid();
            }
            DanmakuApi.LIZ.getClass();
            Single<DanmakuDislikeResp> singleObserveOn = C398430Fd0.LIZ().dislikeDanmaku(aid, strLIZ, i).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            C925940a5t c925940a5t = Functions.LIZLLL;
            singleObserveOn.subscribe(c925940a5t, c925940a5t);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ClickDanmakuCompat(Function0<? extends C0XAI> modelProvider, FragmentActivity fragmentActivity, Fragment lifeCycleFragment, View anchorView, View danmakuView, IDanmakuPlayer danmakuPlayer, String configKey, Set<String> reportFilterIds, Set<CharSequence> reportFilterTextSet, Set<String> dislikeFilterIds, Set<CharSequence> dislikeFilterTextSet) {
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(lifeCycleFragment, "lifeCycleFragment");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(danmakuView, "danmakuView");
        Intrinsics.checkNotNullParameter(danmakuPlayer, "danmakuPlayer");
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(reportFilterIds, "reportFilterIds");
        Intrinsics.checkNotNullParameter(reportFilterTextSet, "reportFilterTextSet");
        Intrinsics.checkNotNullParameter(dislikeFilterIds, "dislikeFilterIds");
        Intrinsics.checkNotNullParameter(dislikeFilterTextSet, "dislikeFilterTextSet");
        this.a = modelProvider;
        this.b = fragmentActivity;
        this.c = lifeCycleFragment;
        this.d = anchorView;
        this.e = danmakuView;
        this.f = danmakuPlayer;
        this.g = configKey;
        this.h = reportFilterIds;
        this.i = reportFilterTextSet;
        this.j = dislikeFilterIds;
        this.k = dislikeFilterTextSet;
        this.f9837m = new RectF();
        this.n = new RectF();
    }
}
