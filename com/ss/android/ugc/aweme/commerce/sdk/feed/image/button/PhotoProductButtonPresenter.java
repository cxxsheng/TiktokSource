package com.ss.android.ugc.aweme.commerce.sdk.feed.image.button;

import X.AbstractC816780VuD;
import X.C1025120cfr;
import X.C1655810t56;
import X.C1657820t8L;
import X.C21629519e6;
import X.C23594096f;
import X.C784110Uic;
import X.C811730Vm4;
import X.RunnableC786090Ulo;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS157S0100000_19;
import Y.AUListenerS20S0201000_1;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.SpecialImageStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PhotoProductButtonPresenter extends AbstractC816780VuD {
    public boolean n;
    public C811730Vm4 o;
    public IFeedSlidesPhotosVM p;
    public C23594096f q;
    public boolean s;
    public final Lazy r = LazyKt__LazyJVMKt.lazy((PhotoProductButtonPresenter$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.image.button.PhotoProductButtonPresenter$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "PhotoProductButtonPresenter$handler$2_invoke");
            return transmitHandler;
        }
    });

    /* renamed from: t, reason: collision with root package name */
    public final RunnableC786090Ulo f9062t = new Runnable() { // from class: X.0Ulo
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.V(true);
        }
    };

    @Override // X.AbstractC816780VuD, X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        C1657820t8L c1657820t8LWC;
        QLiveData<Boolean> qLiveData;
        super.mustUnbind();
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.N) != null) {
            qLiveData.postValue(Boolean.FALSE);
        }
        this.n = false;
        this.o = null;
        V(false);
        C23594096f c23594096f = this.q;
        if (c23594096f != null) {
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.p;
            if (iFeedSlidesPhotosVM != null && (c1657820t8LWC = iFeedSlidesPhotosVM.wC()) != null) {
                c1657820t8LWC.LJFF(c23594096f);
            }
            this.q = null;
        }
        this.p = null;
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Integer numLIZ = this.f2351m.LIZ(videoItemParams);
        C784110Uic c784110Uic = BottomActionReverseConfig.LIZ;
        if (BottomActionReverseConfig.LIZIZ(videoItemParams.getAweme(), numLIZ, videoItemParams.getEventType(), null)) {
            return false;
        }
        W(videoItemParams.getAweme());
        if (this.o == null) {
            return false;
        }
        return true;
    }

    public final void W(Aweme aweme) {
        String str;
        if (!C21629519e6.LJJJJJ(aweme) || this.n || aweme == null) {
            return;
        }
        this.n = true;
        SpecialImageStruct specialImageStruct = aweme.specialImageInfo;
        if (specialImageStruct != null && (str = specialImageStruct.extraInfo) != null) {
            C811730Vm4 c811730Vm4 = null;
            try {
                if (str.length() > 0) {
                    String strOptString = new JSONObject(str).optString("instant_buy_button");
                    if (strOptString != null) {
                        try {
                            c811730Vm4 = (C811730Vm4) GsonProtectorUtils.fromJson(new Gson(), strOptString, new TypeToken<C811730Vm4>() { // from class: X.0Vm5
                            }.getType());
                        } catch (JsonSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.ima.but.pho17", "trin", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e);
                        }
                        this.o = c811730Vm4;
                    }
                }
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.ima.but.pho17", "tjsonobornu", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere("json_format_error");
            }
        }
    }

    public final void V(boolean z) {
        if (this.s == z) {
            return;
        }
        this.s = z;
        if (z) {
            ((Handler) this.r.getValue()).postDelayed(new Runnable() { // from class: X.0Vm3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    QLiveData<Boolean> qLiveData;
                    C1655810t56 c1655810t56 = this.a.f;
                    if (c1655810t56 != null && (qLiveData = c1655810t56.N) != null) {
                        qLiveData.postValue(Boolean.TRUE);
                    }
                }
            }, 100L);
            View view = this.b;
            if (view != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do anim, view: ");
                sb.append(view);
                String info = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(info, "info");
                view.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                int i = layoutParams.height;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS20S0201000_1(i, view, layoutParams, 6));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.setDuration(300L);
                animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
                animatorSet.start();
            }
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        TextView textView;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C811730Vm4 c811730Vm4 = this.o;
        if (c811730Vm4 == null) {
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        try {
            String strLIZ = c811730Vm4.LIZ();
            if (strLIZ != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
            }
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.ima.but.pho17", "inv", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e.getMessage());
        }
        if ((rootView instanceof TextView) && (textView = (TextView) rootView) != null) {
            textView.setText(c811730Vm4.LIZLLL());
            textView.setTextSize(1, c811730Vm4.LJFF());
            textView.setGravity(17);
            try {
                String strLJ = c811730Vm4.LJ();
                if (strLJ != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLJ));
                }
            } catch (IllegalArgumentException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.ima.but.pho17", "inv", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2.getMessage());
            }
        }
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(c811730Vm4.LIZIZ()));
        rootView.setBackground(gradientDrawable);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS18S0200000_4(rootView, this, 108));
        rootView.setVisibility(8);
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.096f, androidx.lifecycle.Observer] */
    @Override // X.AbstractC816780VuD, X.C818380Vwn, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        VideoItemParams videoItemParams;
        Fragment fragment;
        C1025120cfr c1025120cfr;
        final int size;
        List<ImageUrlStruct> list;
        super.mustBind(qModel, qUIManager);
        W(this.j);
        if (this.o != null && (videoItemParams = this.videoItemParams) != null && (fragment = videoItemParams.fragment) != null && (c1025120cfr = videoItemParams.feedItemFragment) != null && c1025120cfr.getActivity() != null && c1025120cfr.requireActivity().getApplication() != null && c1025120cfr.getFragmentManager() != null && fragment.getActivity() != null && fragment.requireActivity().getApplication() != null && fragment.getFragmentManager() != null) {
            if (videoItemParams.fragment != null) {
                this.p = PhotosService.LIZIZ.getFeedSlidesPhotosVM(c1025120cfr);
            }
            IFeedSlidesPhotosVM iFeedSlidesPhotosVM = this.p;
            if (iFeedSlidesPhotosVM != null) {
                Aweme aweme = this.j;
                if (aweme != null && (list = aweme.images) != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                C1657820t8L c1657820t8LWC = iFeedSlidesPhotosVM.wC();
                if (c1657820t8LWC != null) {
                    ?? r0 = new Observer() { // from class: X.096f
                        @Override // androidx.lifecycle.Observer
                        public final void onChanged(Object obj) {
                            Aweme aweme2;
                            Integer num = (Integer) obj;
                            int i = size;
                            if (i != 1) {
                                int i2 = i - 1;
                                if (num != null && num.intValue() == i2 && (aweme2 = this.j) != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("slidesPhotoVM.slidesPhotoPosition, imageCount: ");
                                    sb.append(size);
                                    String info = StringBuilderCache.release(sb);
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    if (C21629519e6.LJJJJI(aweme2)) {
                                        this.V(true);
                                    }
                                }
                            }
                        }
                    };
                    this.q = r0;
                    c1657820t8LWC.LIZJ(c1025120cfr, r0);
                }
            }
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, c1025120cfr.getFactory()).get(FeedItemFragmentVM.class);
            this.e = feedItemFragmentVM;
            if (feedItemFragmentVM != null) {
                feedItemFragmentVM.b.observe(c1025120cfr, new AObjectS157S0100000_19(this, 114));
            }
        }
    }
}
