package com.ss.android.ugc.aweme.shortvideo;

import X.C0TLM;
import X.C1473905j4;
import X.C458550Hrm;
import X.C502410JgK;
import X.C520050KKy;
import X.InterfaceC2251791Cy6;
import Y.ACListenerS84S0100000_48;
import Y.ACallableS16S0301000_12;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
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
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.iac.iacGen.api.IaCCreativeTools;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.CancelPublishDialog;
import com.ss.android.ugc.aweme.autoretry.PublishRetryServiceImpl;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogCallback;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment;
import com.ss.android.ugc.aweme.services.publish.IPublishRetryService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.shortvideo.PublishCommonDialogFragment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class PublishCommonDialogFragment extends Fragment implements IPublishCommonDialogFragment, SceneInterface {
    public static final /* synthetic */ int y = 0;
    public CircularProgressView c;
    public TextView d;
    public ViewGroup e;
    public ViewStub f;
    public FragmentManager h;
    public AnimatorSet j;
    public final IPublishRetryService l;

    /* renamed from: m, reason: collision with root package name */
    public PublishModel f12350m;
    public InterfaceC2251791Cy6 n;
    public CancelPublishDialog o;
    public IPublishCommonDialogCallback p;
    public int q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public String f12351t;
    public boolean u;
    public long v;
    public TransmitHandler w;
    public final PublishCallback x;
    public final ArrayList<ImageView> g = new ArrayList<>();
    public final IAVPublishService k = ((IExternalService) AsyncService.from(IExternalService.class).ensureReady()).publishService();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/PublishCommonDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PublishCommonDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment
    public final PublishCallback getPublishCallback() {
        return this.x;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        IPublishCommonDialogCallback iPublishCommonDialogCallback = this.p;
        if (iPublishCommonDialogCallback != null) {
            iPublishCommonDialogCallback.onProgressViewHide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!AutoRetryController.LIZLLL()) {
            vV();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment
    public final void hide() {
        if (this.h == null) {
            this.h = getFragmentManager();
        }
        FragmentManager fragmentManager = this.h;
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.hide(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        wV(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        wV(false);
        dismissAllowingStateLoss();
        CancelPublishDialog cancelPublishDialog = this.o;
        if (cancelPublishDialog != null) {
            cancelPublishDialog.dismiss();
        }
        super.onDestroy();
    }

    public final boolean uV() {
        return ((IExternalService) AsyncService.from(IExternalService.class).ensureReady()).publishService().nextPublishTaskExist();
    }

    public final void dismissAllowingStateLoss() {
        try {
            if (this.h == null) {
                this.h = getFragmentManager();
            }
            InterfaceC2251791Cy6 interfaceC2251791Cy6 = this.n;
            if (interfaceC2251791Cy6 != null) {
                interfaceC2251791Cy6.LJJLIIIJL();
            }
            FragmentTransaction fragmentTransactionBeginTransaction = this.h.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub51", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public PublishCommonDialogFragment() {
        IPublishRetryService iPublishRetryServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishRetryService.class, false);
        if (serviceFromMap != null) {
            iPublishRetryServiceLIZ = (IPublishRetryService) serviceFromMap;
        } else {
            iPublishRetryServiceLIZ = PublishRetryServiceImpl.LIZ();
        }
        this.l = iPublishRetryServiceLIZ;
        this.q = 0;
        this.s = false;
        this.f12351t = "";
        this.u = false;
        this.v = -1L;
        this.x = new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.PublishCommonDialogFragment.4
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "PublishCommonDialogFragment";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String str, float f) {
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult endResult, PublishModel publishModel) {
                String aid;
                PublishCommonDialogFragment publishCommonDialogFragment = PublishCommonDialogFragment.this;
                publishCommonDialogFragment.getClass();
                if (endResult instanceof C502410JgK) {
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) endResult).LIZ;
                    publishCommonDialogFragment.r = false;
                    publishCommonDialogFragment.s = false;
                    publishCommonDialogFragment.qm(100, true);
                    if (publishCommonDialogFragment.uV()) {
                        publishCommonDialogFragment.anim();
                    } else {
                        publishCommonDialogFragment.dismissAllowingStateLoss();
                    }
                    if (createBaseAwemeResponse instanceof CreateAwemeResponse) {
                        Aweme aweme = ((CreateAwemeResponse) createBaseAwemeResponse).aweme;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = "";
                        }
                        if (!TextUtils.isEmpty(aid)) {
                            CommonFeedService.LIZ().LJIILJJIL(aid);
                        }
                    }
                } else if (endResult instanceof C520050KKy) {
                    String creationId = publishModel.getCreationId();
                    if (AutoRetryController.LJ(creationId)) {
                        publishCommonDialogFragment.s = true;
                        publishCommonDialogFragment.f12351t = creationId;
                    } else {
                        publishCommonDialogFragment.s = false;
                        publishCommonDialogFragment.r = false;
                        publishCommonDialogFragment.qm(0, true);
                        if (publishCommonDialogFragment.uV()) {
                            publishCommonDialogFragment.anim();
                        } else {
                            publishCommonDialogFragment.dismissAllowingStateLoss();
                        }
                    }
                }
                CancelPublishDialog cancelPublishDialog = publishCommonDialogFragment.o;
                if (cancelPublishDialog != null) {
                    cancelPublishDialog.dismiss();
                }
                CancelPublishDialog cancelPublishDialog2 = PublishCommonDialogFragment.this.o;
                if (cancelPublishDialog2 != null) {
                    cancelPublishDialog2.onFinish(endResult, publishModel);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel publishModel) {
                PublishCommonDialogFragment publishCommonDialogFragment = PublishCommonDialogFragment.this;
                if (publishCommonDialogFragment.s && !publishModel.getCreationId().equals(publishCommonDialogFragment.f12351t)) {
                    publishCommonDialogFragment.s = false;
                    publishCommonDialogFragment.vV();
                }
                publishCommonDialogFragment.qm(i, !TextUtils.equals(null, publishModel.getCreationId()));
                if (AVExternalServiceImpl.LIZ().publishService().isPoiOrderRate(publishModel) && !publishCommonDialogFragment.r) {
                    publishCommonDialogFragment.r = true;
                    if (publishCommonDialogFragment.getContext() != null) {
                        PoiOpenPageServiceImpl.LJIIJJI().LJIIIIZZ(publishCommonDialogFragment.getContext());
                    }
                }
                CancelPublishDialog cancelPublishDialog = PublishCommonDialogFragment.this.o;
                if (cancelPublishDialog != null) {
                    cancelPublishDialog.onProgress(i, publishModel);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                if (TextUtils.equals("publish_cancel_finish", str) && (state instanceof C0TLM)) {
                    PublishCommonDialogFragment publishCommonDialogFragment = PublishCommonDialogFragment.this;
                    publishCommonDialogFragment.getClass();
                    String creationId = publishModel.getCreationId();
                    publishCommonDialogFragment.s = true;
                    publishCommonDialogFragment.f12351t = creationId;
                    if (!publishCommonDialogFragment.uV()) {
                        publishCommonDialogFragment.dismissAllowingStateLoss();
                    }
                    CancelPublishDialog cancelPublishDialog = publishCommonDialogFragment.o;
                    if (cancelPublishDialog != null) {
                        cancelPublishDialog.dismiss();
                    }
                }
                CancelPublishDialog cancelPublishDialog2 = PublishCommonDialogFragment.this.o;
                if (cancelPublishDialog2 != null) {
                    cancelPublishDialog2.onStageUpdate(str, state, publishModel, obj);
                }
            }
        };
    }

    public final void vV() {
        List<PublishModel> allPublishModel = this.k.getAllPublishModel();
        ArrayList arrayList = new ArrayList();
        for (PublishModel publishModel : allPublishModel) {
            publishModel.getDraft();
            if (TextUtils.isEmpty(publishModel.getPublishPreviewAid())) {
                arrayList.add(publishModel);
            }
        }
        int size = this.g.size();
        int iMin = Math.min(size, Math.min(arrayList.size(), 2));
        if (iMin < size) {
            for (int i = iMin; i < size; i++) {
                ImageView imageView = this.g.get(i);
                imageView.setImageBitmap(null);
                imageView.setTag(null);
                imageView.setAlpha(0.0f);
                imageView.setBackground(null);
            }
        }
        for (int i2 = 0; i2 < iMin; i2++) {
            PublishModel publishModel2 = (PublishModel) arrayList.get(i2);
            ImageView imageView2 = this.g.get(i2);
            if (imageView2.getTag() == null || TextUtils.isEmpty((String) imageView2.getTag()) || !((String) imageView2.getTag()).equals(publishModel2.getCreationId())) {
                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Task.callInBackground(new ACallableS16S0301000_12(this, publishModel2, imageView2, i2, 1));
            }
        }
    }

    public final void anim() {
        if (this.u) {
            return;
        }
        this.u = true;
        ImageView imageView = this.g.get(0);
        float x = imageView.getX();
        float y2 = imageView.getY();
        ImageView imageView2 = this.g.get(1);
        float x2 = imageView2.getX();
        float y3 = imageView2.getY();
        ImageView imageView3 = this.g.get(2);
        final float x3 = imageView3.getX();
        final float y4 = imageView3.getY();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(y2, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(imageView, 32));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(x2, x);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS193S0100000_6(imageView2, 15));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(imageView, 254));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(y3, y2);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS199S0100000_14(imageView2, 33));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(x3, x2);
        valueAnimatorOfFloat5.addUpdateListener(new AUListenerS193S0100000_6(imageView3, 16));
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(y4, y3);
        valueAnimatorOfFloat6.addUpdateListener(new AUListenerS199S0100000_14(imageView3, 34));
        ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat7.addUpdateListener(new AUListenerS189S0100000_1(imageView3, 256));
        ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat8.addUpdateListener(new AUListenerS189S0100000_1(imageView, 257));
        AnimatorSet animatorSet = this.j;
        if (animatorSet != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.j = animatorSet2;
        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5, valueAnimatorOfFloat6, valueAnimatorOfFloat7, valueAnimatorOfFloat8);
        this.j.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(this.j, new Animator.AnimatorListener() { // from class: X.1Cy5
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                this.c.f.setVisibility(8);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                ImageView imageViewRemove = this.c.g.remove(0);
                imageViewRemove.setAlpha(0.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.c.e, imageViewRemove);
                this.c.g.add(imageViewRemove);
                this.c.e.addView(imageViewRemove, 0);
                imageViewRemove.setX(x3);
                imageViewRemove.setY(y4);
                if (((IExternalService) AsyncService.from(IExternalService.class).ensureReady()).publishService().getAllPublishModel().size() > 0) {
                    this.c.vV();
                }
                this.c.f.setVisibility(0);
                PublishCommonDialogFragment publishCommonDialogFragment = this.c;
                publishCommonDialogFragment.j = null;
                publishCommonDialogFragment.u = false;
            }
        });
        this.j.start();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment
    public final void addPublishModel(PublishModel publishModel) {
        this.f12350m = publishModel;
        if (publishModel == null) {
            hide();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        wV(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment
    public final void attachPublishComponent(BaseComponent<ViewModel> baseComponent) {
        if (baseComponent instanceof InterfaceC2251791Cy6) {
            this.n = (InterfaceC2251791Cy6) baseComponent;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        IPublishCommonDialogCallback iPublishCommonDialogCallback = this.p;
        if (iPublishCommonDialogCallback != null) {
            iPublishCommonDialogCallback.onProgressViewShow();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PublishCommonDialogFragment_onCreate_mHandler");
        this.w = transmitHandler;
    }

    public final void wV(boolean z) {
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(z);
        }
    }

    public final void updateProgress(int i) {
        CircularProgressView circularProgressView = this.c;
        if (circularProgressView != null) {
            circularProgressView.setProgress(i);
            TextView textView = this.d;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("%");
            textView.setText(StringBuilderCache.release(sb));
            if (isAdded()) {
                TextView textView2 = this.d;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(requireContext().getApplicationContext().getString(R.string.__res_0x7f117221));
                sb2.append(i);
                C1473905j4.LIZ(textView2, StringBuilderCache.release(sb2));
            }
        }
    }

    public final void qm(int i, boolean z) {
        if (this.s && this.q > i) {
            return;
        }
        if (!z && this.q >= i) {
            return;
        }
        this.q = i;
        updateProgress(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fi5);
        this.g.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bk_));
        this.g.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxf));
        this.g.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bxg));
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root);
        this.e = viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS84S0100000_48(this, 32));
        ViewCompat.setAccessibilityDelegate(this.e, new AccessibilityDelegateCompat() { // from class: X.0m1m
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.getString(R.string.__res_0x7f117221));
                sb.append(this.a.q);
                view2.setContentDescription(StringBuilderCache.release(sb));
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
            }
        });
        wV(true);
        if (!IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
            this.f.setLayoutInflater(LayoutInflater.from(requireContext()).cloneInContext(new C458550Hrm(requireActivity())));
        }
        View viewInflate = this.f.inflate();
        CircularProgressView circularProgressView = (CircularProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kf__res_0x7f0a4712);
        this.c = circularProgressView;
        circularProgressView.setIndeterminate(false);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.progress);
        updateProgress(this.q);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (!IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater.cloneInContext(new C458550Hrm(requireContext())), R.layout.__res_0x7f0d12a6, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d12a6, viewGroup, false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishCommonDialogFragment
    public final void show(FragmentManager fragmentManager, String str, int i, IPublishCommonDialogCallback iPublishCommonDialogCallback) {
        this.h = fragmentManager;
        this.p = iPublishCommonDialogCallback;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(i, this, str);
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        wV(true);
        if (this.v == -1) {
            this.v = System.currentTimeMillis();
        }
    }
}
