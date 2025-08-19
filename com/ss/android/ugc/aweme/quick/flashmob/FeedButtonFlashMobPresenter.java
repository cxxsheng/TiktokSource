package com.ss.android.ugc.aweme.quick.flashmob;

import X.AbstractC1076190e0E;
import X.C1074500dxV;
import X.C1338840kpr;
import X.C182800gJ;
import X.C182900gK;
import Y.ACListenerS18S0400000_28;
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
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.dux.tools.SimpleColorFilter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.setting.FlashMobFeedExperiment;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class FeedButtonFlashMobPresenter extends AbstractC1076190e0E {
    public final Lazy r = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(this, 607));
    public final Lazy s = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(this, 609));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11941t = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(this, 608));
    public final FeedButtonFlashMobFreqManager u = new FeedButtonFlashMobFreqManager(0);
    public boolean v;

    public final void LJJJJLI() {
        if (this.v) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 37));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kpQ
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getView().setVisibility(8);
                this.a.v = false;
            }
        });
        AsyncQuery query = getQuery();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        query.LJJIFFI(valueAnimatorOfFloat);
        this.v = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<C1074500dxV> qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (C182900gK.LIZ() && feedItemFragmentVM != null) {
            QLiveData<String> qLiveData3 = feedItemFragmentVM.p;
            if (qLiveData3 != null) {
                qLiveData3.observe(fragment, new AObserverS249S0100000_19(this, 44));
            }
            QLiveData<String> qLiveData4 = feedItemFragmentVM.P3;
            if (qLiveData4 != null) {
                qLiveData4.observe(fragment, new AObserverS249S0100000_19(this, 45));
            }
        }
        if (C182800gJ.LIZ() && feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.z4) != null) {
            qLiveData2.observe(fragment, new AObserverS254S0100000_24(this, 38));
        }
        if ((C182900gK.LIZ() || C182800gJ.LIZ()) && feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS258S0100000_28(this, 23));
        }
    }

    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
        if (isViewInitialized() && i != getView().getVisibility()) {
            if (i != 0) {
                if (i == 8) {
                    LJJJJLI();
                }
            } else if (!this.v) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 39));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kpC
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.v = false;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onAnimationStart(android.animation.Animator r6) {
                        /*
                            r5 = this;
                            java.lang.String r0 = "animation"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                            com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter r0 = r5.a
                            android.view.View r1 = r0.getView()
                            r0 = 0
                            r1.setVisibility(r0)
                            com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter r0 = r5.a
                            android.view.View r1 = r0.getView()
                            r0 = 0
                            r1.setAlpha(r0)
                            com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter r0 = r5.a
                            com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobFreqManager r4 = r0.u
                            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LJJIZ()
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                            if (r0 == 0) goto L62
                            java.util.List r0 = r0.getInteractStickerStructs()
                            if (r0 == 0) goto L62
                            java.util.Iterator r3 = r0.iterator()
                        L31:
                            boolean r0 = r3.hasNext()
                            if (r0 == 0) goto L60
                            java.lang.Object r2 = r3.next()
                            r0 = r2
                            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
                            int r1 = r0.getType()
                            r0 = 24
                            if (r1 != r0) goto L31
                        L46:
                            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r2 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r2
                            if (r2 == 0) goto L62
                            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r2.flashMobInfo
                            if (r0 == 0) goto L62
                            java.lang.String r1 = r0.text
                            if (r1 == 0) goto L62
                        L52:
                            com.ss.android.ugc.aweme.quick.flashmob.FeedButtonFlashMobPresenter r0 = r5.a
                            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LJJIZ()
                            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                            r4.LJ(r0, r1)
                            return
                        L60:
                            r2 = 0
                            goto L46
                        L62:
                            java.lang.String r1 = ""
                            goto L52
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1338430kpC.onAnimationStart(android.animation.Animator):void");
                    }
                });
                final ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getView(), "alpha", 0.0f, 1.0f);
                AsyncQuery query = getQuery();
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                query.LJJIFFI(valueAnimatorOfFloat);
                TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.0kpp
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        AsyncQuery query2 = this.a.getQuery();
                        ObjectAnimator objectAnimator = objectAnimatorOfFloat;
                        Intrinsics.checkNotNull(objectAnimator);
                        query2.LJJIFFI(objectAnimator);
                    }
                }, 160L);
                this.v = true;
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Aweme awemeLJJIJLIJ;
        List<InteractStickerStruct> interactStickerStructs;
        Object next;
        FlashMobInfoStruct flashMobInfoStruct;
        String str;
        FlashMobInfoStruct flashMobInfoStruct2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_bottom_button", 31744, false) || !FlashMobFeedExperiment.enable()) {
            return false;
        }
        if (!BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), this.q.LIZ(videoItemParams), videoItemParams.getEventType(), null) && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (interactStickerStructs = awemeLJJIJLIJ.getInteractStickerStructs()) != null) {
            Iterator<T> it = interactStickerStructs.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InteractStickerStruct) next).getType() == 24) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) next;
            if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null && (str = flashMobInfoStruct.text) != null && !StringsKt__StringsKt.isBlank(str)) {
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null && awemeLJJIJLIJ2.isAd()) {
                    return false;
                }
                if (C182900gK.LIZ() || C182800gJ.LIZ()) {
                    if (interactStickerStruct != null && (flashMobInfoStruct2 = interactStickerStruct.flashMobInfo) != null && flashMobInfoStruct2.userHasJoined) {
                        return false;
                    }
                    if (!this.u.LIZ(str) && ABManager.getInstance().getBooleanValue(true, "flash_mob_feed_bottom_button_studio_freq_switch", 31744, true)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        InteractStickerStruct interactStickerStruct;
        Drawable drawable;
        Drawable drawableMutate;
        SmartImageView smartImageView;
        String stringValue;
        GuideBtnStruct guideBtnStruct;
        List<BtnPropertyStruct> list;
        BtnPropertyStruct btnPropertyStruct;
        List<InteractStickerStruct> interactStickerStructs;
        Object next;
        View viewLJJIJL = ((AsyncQuery) this.r.getValue()).LJJIJL();
        if (viewLJJIJL != null) {
            viewLJJIJL.getLayoutParams().height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (interactStickerStructs = awemeLJJIJLIJ.getInteractStickerStructs()) != null) {
            Iterator<T> it = interactStickerStructs.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((InteractStickerStruct) next).getType() == 24) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            interactStickerStruct = (InteractStickerStruct) next;
        } else {
            interactStickerStruct = null;
        }
        LinearLayout linearLayout = (LinearLayout) ((AsyncQuery) this.r.getValue()).LJJIJL();
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS18S0400000_28(linearLayout, interactStickerStruct, this, linearLayout, 5));
        }
        TextView textView = (TextView) ((AsyncQuery) this.s.getValue()).LJJIJL();
        if (textView != null) {
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (guideBtnStruct = awemeLJJIJLIJ2.guideBtn) != null && (list = guideBtnStruct.buttons) != null && (btnPropertyStruct = (BtnPropertyStruct) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                stringValue = btnPropertyStruct.btnText;
            } else {
                stringValue = null;
            }
            if (TextUtils.isEmpty(stringValue) && (stringValue = ABManager.getInstance().getStringValue(true, "flash_mob_feed_bottom_button_text", 31744, "加入挑战")) == null) {
                stringValue = "加入挑战";
            }
            textView.setText(stringValue);
        }
        String buttonIconUrl = C1338840kpr.LIZ().getButtonIconUrl();
        if (buttonIconUrl != null && buttonIconUrl.length() != 0 && (smartImageView = (SmartImageView) ((AsyncQuery) this.f11941t.getValue()).LJJIJL()) != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(buttonIconUrl);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        if (StringUtilKt.isNotNullOrEmpty(C1338840kpr.LIZ().getButtonIconColor())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(C1338840kpr.LIZ().getButtonIconColor());
            String strRelease = StringBuilderCache.release(sb);
            ImageView imageView = (ImageView) ((AsyncQuery) this.f11941t.getValue()).LJJIJL();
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
            View viewLJJIJL2 = ((AsyncQuery) this.r.getValue()).LJJIJL();
            if (viewLJJIJL2 != null) {
                viewLJJIJL2.setBackground(new RippleDrawable(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getView().getContext(), R.color.__res_0x7f06016b)), gradientDrawable, null));
            }
        }
        if (StringUtilKt.isNotNullOrEmpty(C1338840kpr.LIZ().getButtonTextColor())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('#');
            sb3.append(C1338840kpr.LIZ().getButtonTextColor());
            String strRelease3 = StringBuilderCache.release(sb3);
            TextView textView2 = (TextView) ((AsyncQuery) this.s.getValue()).LJJIJL();
            if (textView2 != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease3));
            }
        }
        if (C182900gK.LIZ() || C182800gJ.LIZ()) {
            getView().setVisibility(8);
        }
    }

    @Override // X.AbstractC1076190e0E, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            this.q.LIZ = true;
        }
    }
}
