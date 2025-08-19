package com.ss.android.ugc.aweme.quick.flashmob;

import X.AbstractC1076190e0E;
import X.C1074500dxV;
import X.C10G3;
import X.C1338840kpr;
import X.C182600gH;
import X.C182700gI;
import X.C418520GMl;
import X.C784110Uic;
import Y.ACListenerS40S0200000_28;
import Y.ACallableS415S0100000_28;
import Y.AObserverS249S0100000_19;
import Y.AObserverS254S0100000_24;
import Y.AObserverS258S0100000_28;
import Y.AUListenerS190S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.SimpleColorFilter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FeedButtonFlashMob4ServerPresenter extends AbstractC1076190e0E {
    public final String r = "join_flash_mob";
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11940t;
    public final Lazy u;
    public final FeedButtonFlashMobFreqManager v;
    public boolean w;
    public boolean x;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Task.call(new ACallableS415S0100000_28(this, 22), MobClickHelper.getExecutorService());
    }

    public FeedButtonFlashMob4ServerPresenter() {
        LJJIJLIJ();
        this.s = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(this, 604));
        this.f11940t = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(this, 606));
        this.u = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(this, 605));
        this.v = new FeedButtonFlashMobFreqManager(1);
    }

    public final void LJJJJLI() {
        if (this.w) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 36));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kpq
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getView().setVisibility(8);
                this.a.w = false;
            }
        });
        AsyncQuery query = getQuery();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        query.LJJIFFI(valueAnimatorOfFloat);
        this.w = true;
    }

    public final InteractStickerStruct LJJJJLL() {
        GuideBtnStruct guideBtnStruct;
        List<BtnPropertyStruct> list;
        BtnPropertyStruct btnPropertyStruct;
        String str;
        String aid;
        GuideBtnStruct guideBtnStruct2;
        String str2;
        String str3;
        GuideBtnStruct guideBtnStruct3;
        List<BtnPropertyStruct> list2;
        BtnPropertyStruct btnPropertyStruct2;
        GuideBtnStruct guideBtnStruct4;
        List<BtnPropertyStruct> list3;
        BtnPropertyStruct btnPropertyStruct3;
        String queryParameter;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (guideBtnStruct = awemeLJJIJLIJ.guideBtnDump) == null || (list = guideBtnStruct.buttons) == null || (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) == null || (str = btnPropertyStruct.btnSchema) == null || StringsKt__StringsKt.isBlank(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("sync_stickers");
            } else {
                queryParameter = null;
            }
            InteractStickerStruct[] interactStickerStructArr = (InteractStickerStruct[]) GsonUtil.fromJson(queryParameter, InteractStickerStruct[].class);
            if (interactStickerStructArr != null) {
                for (InteractStickerStruct interactStickerStruct : interactStickerStructArr) {
                    if (interactStickerStruct.getType() == 24) {
                        return interactStickerStruct;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.q.fla1.fee124", "pafla1mp", "java/lang/Exception", ProfileManager.VERSION);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = new StringBuilder("[FeedButtonFlashMob4ServerPresenter#parseFlashMobParams] aweme id: ");
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                aid = awemeLJJIJLIJ2.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append(", mAweme?.guideBtnDump=");
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null) {
                guideBtnStruct2 = awemeLJJIJLIJ3.guideBtnDump;
            } else {
                guideBtnStruct2 = null;
            }
            sb.append(guideBtnStruct2);
            sb.append(", text=");
            Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
            if (awemeLJJIJLIJ4 != null && (guideBtnStruct4 = awemeLJJIJLIJ4.guideBtnDump) != null && (list3 = guideBtnStruct4.buttons) != null && (btnPropertyStruct3 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null) {
                str2 = btnPropertyStruct3.btnText;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append(", schema=");
            Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
            if (awemeLJJIJLIJ5 != null && (guideBtnStruct3 = awemeLJJIJLIJ5.guideBtnDump) != null && (list2 = guideBtnStruct3.buttons) != null && (btnPropertyStruct2 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                str3 = btnPropertyStruct2.btnSchema;
            } else {
                str3 = null;
            }
            sb.append(str3);
            ToolsLogUtil.e(c418520GMl, sb.toString());
            return null;
        }
    }

    public final void LJJJJZ(boolean z) {
        if (this.r != null && this.x && this.d) {
            if (!z || getView().getVisibility() == 0) {
                this.x = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL(this.r, LJJIZ().getAweme(), LJJIZ().getEventType(), null, null, false, null);
            }
        }
    }

    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        if (!isViewInitialized() || i == getView().getVisibility()) {
            return false;
        }
        if (i != 0) {
            if (i == 8) {
                LJJJJLI();
            }
        } else if (!this.w) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 38));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kpn
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.w = false;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.getView().setVisibility(0);
                    this.a.getView().setAlpha(0.0f);
                }
            });
            final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 0.0f, 1.0f);
            AsyncQuery query = getQuery();
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            query.LJJIFFI(valueAnimatorOfFloat);
            TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.0kpo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AsyncQuery query2 = this.a.getQuery();
                    ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                    Intrinsics.checkNotNull(objectAnimator);
                    query2.LJJIFFI(objectAnimator);
                }
            }, 160L);
            this.w = true;
            LJJJJZ(false);
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<C1074500dxV> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = LJJIZ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS903S0100000_19(this, 570));
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (C182700gI.LIZ() && feedItemFragmentVM != null) {
            QLiveData<String> qLiveData2 = feedItemFragmentVM.p;
            if (qLiveData2 != null) {
                qLiveData2.observe(fragment, new AObserverS249S0100000_19(this, 42));
            }
            QLiveData<String> qLiveData3 = feedItemFragmentVM.P3;
            if (qLiveData3 != null) {
                qLiveData3.observe(fragment, new AObserverS249S0100000_19(this, 43));
            }
        }
        if (C182600gH.LIZ() && feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.z4) != null) {
            qLiveData.observe(fragment, new AObserverS254S0100000_24(this, 37));
        }
        if (!C182700gI.LIZ() && !C182600gH.LIZ()) {
            if (feedItemFragmentVM == null) {
                return;
            }
        } else {
            if (feedItemFragmentVM == null) {
                return;
            }
            QLiveData<Boolean> qLiveData4 = feedItemFragmentVM.b;
            if (qLiveData4 != null) {
                qLiveData4.observe(fragment, new AObserverS258S0100000_28(this, 21));
            }
        }
        QLiveData<Boolean> qLiveData5 = feedItemFragmentVM.b;
        if (qLiveData5 != null) {
            qLiveData5.observe(fragment, new AObserverS258S0100000_28(this, 22));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Drawable drawable;
        Drawable drawableMutate;
        SmartImageView smartImageView;
        String str;
        GuideBtnStruct guideBtnStruct;
        List<BtnPropertyStruct> list;
        BtnPropertyStruct btnPropertyStruct;
        View viewLJJIJL = ((AsyncQuery) this.s.getValue()).LJJIJL();
        if (viewLJJIJL != null) {
            viewLJJIJL.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            viewLJJIJL.requestLayout();
        }
        View viewLJJIJL2 = ((AsyncQuery) this.s.getValue()).LJJIJL();
        if (viewLJJIJL2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL2, new ACListenerS40S0200000_28(viewLJJIJL2, this, 19));
        }
        TextView textView = (TextView) ((AsyncQuery) this.f11940t.getValue()).LJJIJL();
        if (textView != null) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (guideBtnStruct = awemeLJJIJLIJ.guideBtnDump) != null && (list = guideBtnStruct.buttons) != null && (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                str = btnPropertyStruct.btnText;
            } else {
                str = null;
            }
            textView.setText(str);
        }
        String buttonIconUrl = C1338840kpr.LIZ().getButtonIconUrl();
        if (buttonIconUrl != null && buttonIconUrl.length() != 0 && (smartImageView = (SmartImageView) ((AsyncQuery) this.u.getValue()).LJJIJL()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(buttonIconUrl);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        if (StringUtilKt.isNotNullOrEmpty(C1338840kpr.LIZ().getButtonIconColor())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(C1338840kpr.LIZ().getButtonIconColor());
            String strRelease = StringBuilderCache.release(sb);
            ImageView imageView = (ImageView) ((AsyncQuery) this.u.getValue()).LJJIJL();
            if (imageView != null && (drawable = ContextCompat.getDrawable(imageView.getContext(), R.drawable.__res_0x7f082630)) != null && (drawableMutate = drawable.mutate()) != null) {
                drawableMutate.setColorFilter(new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease)));
                imageView.setImageDrawable(drawableMutate);
            }
        }
        if (StringUtilKt.isNotNullOrEmpty(C1338840kpr.LIZ().getButtonBgColor())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('#');
            sb2.append(C1338840kpr.LIZ().getButtonBgColor());
            String strRelease2 = StringBuilderCache.release(sb2);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease2));
            View viewLJJIJL3 = ((AsyncQuery) this.s.getValue()).LJJIJL();
            if (viewLJJIJL3 != null) {
                viewLJJIJL3.setBackground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), R.color.__res_0x7f06016b)), gradientDrawable, null));
            }
        }
        if (StringUtilKt.isNotNullOrEmpty(C1338840kpr.LIZ().getButtonTextColor())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('#');
            sb3.append(C1338840kpr.LIZ().getButtonTextColor());
            String strRelease3 = StringBuilderCache.release(sb3);
            TextView textView2 = (TextView) ((AsyncQuery) this.f11940t.getValue()).LJJIJL();
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease3));
            }
        }
        if (C182700gI.LIZ() || C182600gH.LIZ()) {
            getView().setVisibility(8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Boolean] */
    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String str;
        String str2;
        String aid;
        GuideBtnStruct guideBtnStruct;
        String str3;
        GuideBtnStruct guideBtnStruct2;
        List<BtnPropertyStruct> list;
        BtnPropertyStruct btnPropertyStruct;
        GuideBtnStruct guideBtnStruct3;
        List<BtnPropertyStruct> list2;
        BtnPropertyStruct btnPropertyStruct2;
        String str4;
        GuideBtnStruct guideBtnStruct4;
        List<BtnPropertyStruct> list3;
        BtnPropertyStruct btnPropertyStruct3;
        GuideBtnStruct guideBtnStruct5;
        List<BtnPropertyStruct> list4;
        BtnPropertyStruct btnPropertyStruct4;
        String str5;
        String aid2;
        GuideBtnStruct guideBtnStruct6;
        String str6;
        String str7;
        GuideBtnStruct guideBtnStruct7;
        List<BtnPropertyStruct> list5;
        BtnPropertyStruct btnPropertyStruct5;
        GuideBtnStruct guideBtnStruct8;
        List<BtnPropertyStruct> list6;
        BtnPropertyStruct btnPropertyStruct6;
        GuideBtnStruct guideBtnStruct9;
        List<BtnPropertyStruct> list7;
        BtnPropertyStruct btnPropertyStruct7;
        GuideBtnStruct guideBtnStruct10;
        List<BtnPropertyStruct> list8;
        BtnPropertyStruct btnPropertyStruct8;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        Integer numLIZ = this.q.LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(aweme, numLIZ, eventType, this.r)) {
            return false;
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String str8 = null;
        Boolean bool = null;
        ?? ValueOf = 0;
        str8 = null;
        str8 = null;
        str8 = null;
        if (awemeLJJIJLIJ != null && awemeLJJIJLIJ.guideBtnDump != null) {
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (guideBtnStruct10 = awemeLJJIJLIJ2.guideBtnDump) != null && (list8 = guideBtnStruct10.buttons) != null && (btnPropertyStruct8 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list8, 0)) != null) {
                str = btnPropertyStruct8.btnText;
            } else {
                str = null;
            }
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null && (guideBtnStruct9 = awemeLJJIJLIJ3.guideBtnDump) != null && (list7 = guideBtnStruct9.buttons) != null && (btnPropertyStruct7 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list7, 0)) != null) {
                str2 = btnPropertyStruct7.btnSchema;
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && awemeLJJIJLIJ4.isAd()) {
                    return false;
                }
                if (C182700gI.LIZ() || C182600gH.LIZ()) {
                    Aweme awemeLJJIJLIJ5 = LJJIJLIJ();
                    if (awemeLJJIJLIJ5 != null && (guideBtnStruct5 = awemeLJJIJLIJ5.guideBtnDump) != null && (list4 = guideBtnStruct5.buttons) != null && (btnPropertyStruct4 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list4, 0)) != null && (str5 = btnPropertyStruct4.btnSchema) != null && !StringsKt__StringsKt.isBlank(str5)) {
                        try {
                            Uri uri = Uri.parse(str5);
                            if (uri != null) {
                                ValueOf = Boolean.valueOf(uri.getBooleanQueryParameter("user_has_joined", false));
                                bool = ValueOf;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.q.fla1.fee124", "pafla1musfla", "java/lang/Exception", ProfileManager.VERSION);
                            C418520GMl c418520GMl = C418520GMl.LIZIZ;
                            StringBuilder sb = new StringBuilder("[FeedButtonFlashMob4ServerPresenter#parseFlashMobUserFlag] aweme id: ");
                            Aweme awemeLJJIJLIJ6 = LJJIJLIJ();
                            if (awemeLJJIJLIJ6 != null) {
                                aid2 = awemeLJJIJLIJ6.getAid();
                            } else {
                                aid2 = ValueOf;
                            }
                            sb.append(aid2);
                            sb.append(", mAweme?.guideBtnDump=");
                            Aweme awemeLJJIJLIJ7 = LJJIJLIJ();
                            if (awemeLJJIJLIJ7 != null) {
                                guideBtnStruct6 = awemeLJJIJLIJ7.guideBtnDump;
                            } else {
                                guideBtnStruct6 = ValueOf;
                            }
                            sb.append(guideBtnStruct6);
                            sb.append(", text=");
                            Aweme awemeLJJIJLIJ8 = LJJIJLIJ();
                            if (awemeLJJIJLIJ8 != null && (guideBtnStruct8 = awemeLJJIJLIJ8.guideBtnDump) != null && (list6 = guideBtnStruct8.buttons) != null && (btnPropertyStruct6 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list6, 0)) != null) {
                                str6 = btnPropertyStruct6.btnText;
                            } else {
                                str6 = ValueOf;
                            }
                            sb.append(str6);
                            sb.append(", schema=");
                            Aweme awemeLJJIJLIJ9 = LJJIJLIJ();
                            if (awemeLJJIJLIJ9 != null && (guideBtnStruct7 = awemeLJJIJLIJ9.guideBtnDump) != null && (list5 = guideBtnStruct7.buttons) != null && (btnPropertyStruct5 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list5, 0)) != null) {
                                str7 = btnPropertyStruct5.btnSchema;
                            } else {
                                str7 = ValueOf;
                            }
                            sb.append(str7);
                            ToolsLogUtil.e(c418520GMl, sb.toString());
                            bool = ValueOf;
                        }
                    } else {
                        bool = Boolean.FALSE;
                    }
                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                        return false;
                    }
                    FeedButtonFlashMobFreqManager feedButtonFlashMobFreqManager = this.v;
                    Aweme awemeLJJIJLIJ10 = LJJIJLIJ();
                    if (awemeLJJIJLIJ10 == null || (guideBtnStruct4 = awemeLJJIJLIJ10.guideBtnDump) == null || (list3 = guideBtnStruct4.buttons) == null || (btnPropertyStruct3 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) == null || (str4 = btnPropertyStruct3.btnText) == null) {
                        str4 = "";
                    }
                    if (!feedButtonFlashMobFreqManager.LIZ(str4) && ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_bottom_button_studio_freq_switch", 31744, true)) {
                        return false;
                    }
                }
                return true;
            }
            C418520GMl c418520GMl2 = C418520GMl.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[FeedButtonFlashMob4ServerPresenter#checkData] aweme id: ");
            Aweme awemeLJJIJLIJ11 = LJJIJLIJ();
            if (awemeLJJIJLIJ11 != null) {
                aid = awemeLJJIJLIJ11.getAid();
            } else {
                aid = null;
            }
            sb2.append(aid);
            sb2.append(", mAweme?.guideBtnDump=");
            Aweme awemeLJJIJLIJ12 = LJJIJLIJ();
            if (awemeLJJIJLIJ12 != null) {
                guideBtnStruct = awemeLJJIJLIJ12.guideBtnDump;
            } else {
                guideBtnStruct = null;
            }
            sb2.append(guideBtnStruct);
            sb2.append(", text=");
            Aweme awemeLJJIJLIJ13 = LJJIJLIJ();
            if (awemeLJJIJLIJ13 != null && (guideBtnStruct3 = awemeLJJIJLIJ13.guideBtnDump) != null && (list2 = guideBtnStruct3.buttons) != null && (btnPropertyStruct2 = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                str3 = btnPropertyStruct2.btnText;
            } else {
                str3 = null;
            }
            sb2.append(str3);
            sb2.append(", schema=");
            Aweme awemeLJJIJLIJ14 = LJJIJLIJ();
            if (awemeLJJIJLIJ14 != null && (guideBtnStruct2 = awemeLJJIJLIJ14.guideBtnDump) != null && (list = guideBtnStruct2.buttons) != null && (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                str8 = btnPropertyStruct.btnSchema;
            }
            sb2.append(str8);
            ToolsLogUtil.e(c418520GMl2, StringBuilderCache.release(sb2));
        }
        return false;
    }

    @Override // X.AbstractC1076190e0E, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            if (C182700gI.LIZ() || C182600gH.LIZ()) {
                this.q.LIZ = true;
            }
        }
    }
}
