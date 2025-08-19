package com.ss.android.ugc.aweme.shortvideo;

import X.C0R63;
import X.C0XNL;
import X.C1473905j4;
import X.C458550Hrm;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C545560LLb;
import X.InterfaceC2251791Cy6;
import Y.ACallableS16S0301000_12;
import Y.AObjectS335S0100000_48;
import Y.AObserverS274S0100000_48;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publish.event.PublishViewModel;
import com.ss.android.ugc.aweme.service.HomepageDetailService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class PublishDialogFragment extends Fragment implements PublishCallback, View.OnClickListener, IPublishDialogFragment, SceneInterface {
    public static final /* synthetic */ int c = 0;
    public AnimatorSet animatorSet;
    public ImageView coverImageView;
    public ImageView coverImageView2;
    public ImageView coverImageView3;
    public FragmentManager fragmentManager;
    public InterfaceC2251791Cy6 mComponent;
    public boolean mHasShowDialog;
    public TextView mProgressText;
    public CircularProgressView mProgressView;
    public PublishViewModel mPublishViewModel;
    public IMainActivity mainActivity;
    public int progress;
    public ViewStub progressFrameLayout;
    public PublishModel publishModel;
    public ViewGroup rootView;
    public IAVPublishService publishService = IExternalService.Companion.getOrDefault().publishService();
    public ArrayList<ImageView> imageViews = new ArrayList<>();
    public boolean isCancelTask = false;
    public boolean isAnim = false;

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public PublishCallback getPublishCallback() {
        return this;
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/PublishDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PublishDialogFragment";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        refershImage();
    }

    public String getEnterFrom() {
        return HomepageDetailService.LIZ().LJJIIJZLJL(getActivity());
    }

    public final void dismissAllowingStateLoss() {
        if (this.fragmentManager == null) {
            this.fragmentManager = getFragmentManager();
        }
        InterfaceC2251791Cy6 interfaceC2251791Cy6 = this.mComponent;
        if (interfaceC2251791Cy6 != null) {
            interfaceC2251791Cy6.LJJLIIIJL();
        }
        FragmentTransaction fragmentTransactionBeginTransaction = this.fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(false);
        }
        dismissAllowingStateLoss();
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onDestroy");
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public void hide() {
        if (this.fragmentManager == null) {
            this.fragmentManager = getFragmentManager();
        }
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.hide(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(false);
        }
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment hide");
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public boolean needHidePublishViewOnFamiliarTab() {
        boolean zIsQuickShareToStory = true;
        try {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrDefault().modelService() == null || companion.getOrDefault().modelService().videoPublishEditModelService() == null || this.publishModel == null) {
                return true;
            }
            zIsQuickShareToStory = true ^ companion.getOrDefault().modelService().videoPublishEditModelService().isQuickShareToStory(this.publishModel.getEditModel());
            return zIsQuickShareToStory;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub10", "neehipubvofamtab", "java/lang/Exception", ProfileManager.VERSION);
            return zIsQuickShareToStory;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public void show() {
        if (this.fragmentManager == null) {
            this.fragmentManager = getFragmentManager();
        }
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
        fragmentTransactionBeginTransaction.show(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(true);
        }
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment show");
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public void tryShowIfNeed() {
        try {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrDefault().modelService() != null && companion.getOrDefault().modelService().videoPublishEditModelService() != null && this.publishModel != null && companion.getOrDefault().modelService().videoPublishEditModelService().isQuickShareToStory(this.publishModel.getEditModel())) {
                show();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub10", "trsifnee", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void refershImage() {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull == null) {
            return;
        }
        IAVPublishService iAVPublishServicePublishService = orNull.publishService();
        List<PublishModel> allPublishModel = this.publishService.getAllPublishModel();
        Iterator<PublishModel> it = allPublishModel.iterator();
        while (it.hasNext()) {
            it.next().getDraft();
        }
        int size = this.imageViews.size();
        int iMin = Math.min(size, Math.min(allPublishModel.size(), 2));
        if (iMin < size) {
            for (int i = iMin; i < size; i++) {
                ImageView imageView = this.imageViews.get(i);
                imageView.setImageBitmap(null);
                imageView.setTag(null);
                imageView.setAlpha(0.0f);
                imageView.setBackground(null);
            }
        }
        for (int i2 = 0; i2 < iMin; i2++) {
            PublishModel publishModel = allPublishModel.get(i2);
            ImageView imageView2 = this.imageViews.get(i2);
            if (imageView2.getTag() == null || TextUtils.isEmpty((String) imageView2.getTag()) || !((String) imageView2.getTag()).equals(publishModel.getCreationId())) {
                Task.callInBackground(new ACallableS16S0301000_12(iAVPublishServicePublishService, publishModel, imageView2, i2, 2));
            }
        }
    }

    public void anim() {
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment anim  start");
        if (this.isAnim) {
            return;
        }
        this.isAnim = true;
        ImageView imageView = this.imageViews.get(0);
        float x = imageView.getX();
        float y = imageView.getY();
        ImageView imageView2 = this.imageViews.get(1);
        float x2 = imageView2.getX();
        float y2 = imageView2.getY();
        ImageView imageView3 = this.imageViews.get(2);
        final float x3 = imageView3.getX();
        final float y3 = imageView3.getY();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(y, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(imageView, 28));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(x2, x);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS193S0100000_6(imageView2, 13));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(imageView, 247));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(y2, y);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS199S0100000_14(imageView2, 29));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(x3, x2);
        valueAnimatorOfFloat5.addUpdateListener(new AUListenerS193S0100000_6(imageView3, 14));
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(y3, y2);
        valueAnimatorOfFloat6.addUpdateListener(new AUListenerS199S0100000_14(imageView3, 30));
        ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat7.addUpdateListener(new AUListenerS189S0100000_1(imageView3, 250));
        ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat8.addUpdateListener(new AUListenerS189S0100000_1(imageView, 251));
        AnimatorSet animatorSet = this.animatorSet;
        if (animatorSet != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.animatorSet = animatorSet2;
        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5, valueAnimatorOfFloat6, valueAnimatorOfFloat7, valueAnimatorOfFloat8);
        this.animatorSet.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(this.animatorSet, new Animator.AnimatorListener() { // from class: X.1Cy9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.c.progressFrameLayout.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ImageView imageViewRemove = this.c.imageViews.remove(0);
                imageViewRemove.setAlpha(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c.rootView, imageViewRemove);
                this.c.imageViews.add(imageViewRemove);
                this.c.rootView.addView(imageViewRemove, 0);
                imageViewRemove.setX(x3);
                imageViewRemove.setY(y3);
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && orNull.publishService().getAllPublishModel().size() > 0) {
                    this.c.refershImage();
                }
                this.c.progressFrameLayout.setVisibility(0);
                PublishDialogFragment publishDialogFragment = this.c;
                publishDialogFragment.animatorSet = null;
                publishDialogFragment.isAnim = false;
                C545560LLb.LIZJ.LJIIJ("PublishDialogFragment anim  end");
            }
        });
        this.animatorSet.start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public void attachPublishComponent(BaseComponent<ViewModel> baseComponent) {
        if (baseComponent instanceof InterfaceC2251791Cy6) {
            this.mComponent = (InterfaceC2251791Cy6) baseComponent;
        }
    }

    public void setProgress(int i) {
        if (this.isCancelTask && this.progress > i) {
            return;
        }
        this.progress = i;
        updateProgress(i);
    }

    public void com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment__onClick$___twin___(View view) {
        if (this.mainActivity != null && this.publishModel != null) {
            CreativeMonitorExperiment.LJII("click_publishing_toast", new AObjectS335S0100000_48(this, 14));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public void addPublishId(String str) {
        this.publishModel = this.publishService.getPublishModel(str);
        if (this.mainActivity != null && !TextUtils.isEmpty(str) && this.publishModel != null) {
            CreativeMonitorExperiment.LJII("publishing_toast_show", new AObjectS335S0100000_48(this, 11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof IMainActivity) {
            IMainActivity iMainActivity = (IMainActivity) context;
            this.mainActivity = iMainActivity;
            PublishViewModel publishViewModel = (PublishViewModel) C0R63.LIZIZ(this, (FragmentActivity) iMainActivity, null).get(PublishViewModel.class);
            this.mPublishViewModel = publishViewModel;
            ((LiveData) publishViewModel.a.getValue()).observe(this, new AObserverS274S0100000_48(this, 29));
        }
    }

    public final void updateProgress(int i) {
        CircularProgressView circularProgressView = this.mProgressView;
        if (circularProgressView != null) {
            circularProgressView.setProgress(i);
            TextView textView = this.mProgressText;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("%");
            textView.setText(StringBuilderCache.release(sb));
            if (isAdded()) {
                TextView textView2 = this.mProgressText;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getContext().getApplicationContext().getString(R.string.__res_0x7f117221));
                sb2.append(i);
                C1473905j4.LIZ(textView2, StringBuilderCache.release(sb2));
            }
        }
    }

    public static void com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PublishDialogFragment publishDialogFragment, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publishDialogFragment, view);
        } else {
            OperateMonitor.onClick(view, publishDialogFragment.getClass().getName());
            com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(publishDialogFragment, view);
        }
    }

    public static /* synthetic */ void uV(PublishDialogFragment publishDialogFragment, EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("creation_id", publishDialogFragment.publishModel.getCreationId());
        eventMapBuilder.appendParam("video_type", publishDialogFragment.publishModel.getPublishType());
        eventMapBuilder.appendParam("enter_from", publishDialogFragment.getEnterFrom());
    }

    public static /* synthetic */ void vV(PublishDialogFragment publishDialogFragment, EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("creation_id", publishDialogFragment.publishModel.getCreationId());
        eventMapBuilder.appendParam("video_type", publishDialogFragment.publishModel.getPublishType());
        eventMapBuilder.appendParam("enter_from", publishDialogFragment.getEnterFrom());
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public void addAndHide(FragmentManager fragmentManager, String str) {
        this.fragmentManager = fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.y_v_res_0x7f0aa512, this, str);
        fragmentTransactionBeginTransaction.hide(this);
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        setProgress(i);
        if (AVExternalServiceImpl.LIZ().publishService().isPoiOrderRate(publishModel) && !this.mHasShowDialog) {
            this.mHasShowDialog = true;
            if (getContext() != null) {
                PoiOpenPageServiceImpl.LJIIJJI().LJIIIIZZ(getContext());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public void show(FragmentManager fragmentManager, String str) {
        this.fragmentManager = fragmentManager;
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.y_v_res_0x7f0aa512, this, str);
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(true);
        }
    }

    public static void com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PublishDialogFragment publishDialogFragment, View view) {
        String simpleName;
        publishDialogFragment.com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(publishDialogFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub10", "com_ss_android_ugc_aweme_shortvideo_PublishDialogFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, float f) {
        int iMax;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= (height * 3) / 4) {
            int i = (width * 4) / 3;
            iMax = Math.max((height - i) / 2, 0);
            height = i;
        } else {
            iMax = 0;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, width, height);
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, new Rect(0, iMax, width, bitmap.getHeight() - iMax), rect, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult endResult, PublishModel publishModel) {
        String aid;
        if (endResult instanceof C502410JgK) {
            CreateAwemeResponse createAwemeResponse = (CreateAwemeResponse) ((C502410JgK) endResult).LIZ;
            C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onSuccess");
            this.mHasShowDialog = false;
            this.isCancelTask = false;
            setProgress(100);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && orNull.publishService().nextPublishTaskExist()) {
                anim();
            } else {
                dismissAllowingStateLoss();
            }
            Aweme aweme = createAwemeResponse.aweme;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = "";
            }
            if (!TextUtils.isEmpty(aid)) {
                CommonFeedService.LIZ().LJIILJJIL(aid);
                return;
            }
            return;
        }
        if (endResult instanceof C520050KKy) {
            C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onError");
            this.mHasShowDialog = false;
            setProgress(0);
            IExternalService orNull2 = IExternalService.Companion.getOrNull();
            if (orNull2 != null && orNull2.publishService().nextPublishTaskExist()) {
                anim();
                return;
            } else {
                dismissAllowingStateLoss();
                return;
            }
        }
        if (!(endResult instanceof C519560KJb)) {
            return;
        }
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onCancel");
        this.isCancelTask = true;
        if (this.publishService.getPublishTaskSize() != 0) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.progressFrameLayout = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fi5);
        this.coverImageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk_);
        this.coverImageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxf);
        this.coverImageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxg);
        this.imageViews.add(this.coverImageView);
        this.imageViews.add(this.coverImageView2);
        this.imageViews.add(this.coverImageView3);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        this.rootView = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(true);
        }
        ViewCompat.setAccessibilityDelegate(this.rootView, new AccessibilityDelegateCompat() { // from class: X.0hlm
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.getString(R.string.__res_0x7f117221));
                sb.append(this.a.progress);
                view2.setContentDescription(StringBuilderCache.release(sb));
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
            }
        });
        if (!IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
            this.progressFrameLayout.setLayoutInflater(LayoutInflater.from(requireContext()).cloneInContext(new C458550Hrm(requireActivity())));
        }
        View viewInflate = this.progressFrameLayout.inflate();
        CircularProgressView circularProgressView = (CircularProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kf__res_0x7f0a4712);
        this.mProgressView = circularProgressView;
        circularProgressView.setIndeterminate(false);
        this.mProgressText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.progress);
        updateProgress(this.progress);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onCreateView");
        if (!IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater.cloneInContext(new C458550Hrm(requireContext())), R.layout.__res_0x7f0d12a6, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d12a6, viewGroup, false);
    }
}
