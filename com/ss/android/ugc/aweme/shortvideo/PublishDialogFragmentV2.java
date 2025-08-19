package com.ss.android.ugc.aweme.shortvideo;

import X.C03I7;
import X.C0GHI;
import X.C0LC6;
import X.C0R63;
import X.C0TLM;
import X.C0XNL;
import X.C1473905j4;
import X.C1BN0;
import X.C1BSO;
import X.C1G59;
import X.C2251841CyB;
import X.C458550Hrm;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C545560LLb;
import X.InterfaceC1234520i7b;
import X.InterfaceC2251791Cy6;
import Y.ACallableS16S0301000_12;
import Y.AObjectS335S0100000_48;
import Y.AObserverS274S0100000_48;
import Y.ARunnableS384S0100000_48;
import Y.AUListenerS189S0100000_1;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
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
import androidx.core.util.Pair;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.autoretry.CancelPublishDialog;
import com.ss.android.ugc.aweme.autoretry.PublishRetryServiceImpl;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.CommonFeedService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.main.landing.publish.PublishLandingServiceImpl;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.publish.PublishProgressOpt;
import com.ss.android.ugc.aweme.publish.event.PublishViewModel;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment;
import com.ss.android.ugc.aweme.services.publish.IPublishRetryService;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.shortvideo.PublishDialogFragmentV2;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.wavepublish.MLVProgressFromZeroDurationThreshold;
import com.ss.android.ugc.aweme.wavepublish.MLVPublishProgressStartFromZero;
import com.ss.android.ugc.aweme.wavepublish.PublishProgressFreezeMobHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public class PublishDialogFragmentV2 extends Fragment implements View.OnClickListener, IPublishDialogFragment, SceneInterface {
    public static final /* synthetic */ int E = 0;
    public final int A;
    public Pair<String, Integer> B;
    public final PublishProgressFreezeMobHelper C;
    public final PublishCallback D;
    public CircularProgressView c;
    public TextView d;
    public ViewGroup e;
    public ViewStub f;
    public TextView h;
    public FragmentManager j;
    public AnimatorSet k;

    /* renamed from: m, reason: collision with root package name */
    public final IPublishRetryService f12352m;
    public PublishModel n;
    public IMainActivity o;
    public InterfaceC2251791Cy6 p;
    public CancelPublishDialog q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12353t;
    public String u;
    public boolean v;
    public long w;
    public TransmitHandler x;
    public boolean y;
    public boolean z;
    public final ArrayList<ImageView> g = new ArrayList<>();
    public final IAVPublishService l = IExternalService.Companion.getOrDefault().publishService();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/PublishDialogFragmentV2";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PublishDialogFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final PublishCallback getPublishCallback() {
        return this.D;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!AutoRetryController.LIZLLL()) {
            xV();
        }
    }

    public final void dismissAllowingStateLoss() {
        if (this.j == null) {
            this.j = getFragmentManager();
        }
        InterfaceC2251791Cy6 interfaceC2251791Cy6 = this.p;
        if (interfaceC2251791Cy6 != null) {
            interfaceC2251791Cy6.LJJLIIIJL();
        }
        FragmentManager fragmentManager = this.j;
        if (fragmentManager != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        AV(false);
        dismissAllowingStateLoss();
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onDestroy");
        CancelPublishDialog cancelPublishDialog = this.q;
        if (cancelPublishDialog != null) {
            cancelPublishDialog.dismiss();
        }
        super.onDestroy();
    }

    public final boolean wV() {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && orNull.publishService().nextPublishTaskExist()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final void hide() {
        log("hide");
        if (this.j == null) {
            this.j = getFragmentManager();
        }
        FragmentManager fragmentManager = this.j;
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.hide(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        AV(false);
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final void show() {
        log("show");
        if (this.j == null) {
            this.j = getFragmentManager();
        }
        FragmentManager fragmentManager = this.j;
        if (fragmentManager == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        if (!isVisible()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
        }
        fragmentTransactionBeginTransaction.show(this);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        AV(true);
        if (this.w == -1) {
            this.w = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final boolean needHidePublishViewOnFamiliarTab() {
        boolean zIsQuickShareToStory = true;
        try {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrDefault().modelService() == null || companion.getOrDefault().modelService().videoPublishEditModelService() == null || this.n == null) {
                return true;
            }
            zIsQuickShareToStory = true ^ companion.getOrDefault().modelService().videoPublishEditModelService().isQuickShareToStory(this.n.getEditModel());
            return zIsQuickShareToStory;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub9", "neehipubvofamtab", "java/lang/Exception", ProfileManager.VERSION);
            return zIsQuickShareToStory;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final void tryShowIfNeed() {
        try {
            IExternalService.Companion companion = IExternalService.Companion;
            if (companion.getOrDefault().modelService() != null && companion.getOrDefault().modelService().videoPublishEditModelService() != null && this.n != null && companion.getOrDefault().modelService().videoPublishEditModelService().isQuickShareToStory(this.n.getEditModel())) {
                show();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub9", "trsifnee", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public PublishDialogFragmentV2() {
        IPublishRetryService iPublishRetryServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishRetryService.class, false);
        if (serviceFromMap != null) {
            iPublishRetryServiceLIZ = (IPublishRetryService) serviceFromMap;
        } else {
            iPublishRetryServiceLIZ = PublishRetryServiceImpl.LIZ();
        }
        this.f12352m = iPublishRetryServiceLIZ;
        this.r = 0;
        this.f12353t = false;
        this.u = "";
        this.v = false;
        this.w = -1L;
        this.y = false;
        this.z = false;
        this.A = -1;
        this.B = Pair.create("null", 0);
        this.C = new PublishProgressFreezeMobHelper();
        this.D = new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.PublishDialogFragmentV2.4
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "PublishDialogFragment";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i, PublishModel publishModel) {
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String currentStage, float f) {
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStageUpdateV2,  currentStage:,");
                sb.append(currentStage);
                sb.append(" currentStageProgressRate:,");
                sb.append(f);
                C1G59.LIZLLL(c0ghi, "PublishDialogFragmentV2", StringBuilderCache.release(sb));
                PublishProgressFreezeMobHelper publishProgressFreezeMobHelper = PublishDialogFragmentV2.this.C;
                publishProgressFreezeMobHelper.getClass();
                Intrinsics.checkNotNullParameter(currentStage, "currentStage");
                publishProgressFreezeMobHelper.LIZ = currentStage;
                publishProgressFreezeMobHelper.LIZIZ = Integer.valueOf((int) (f * 100));
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i, PublishModel publishModel) {
                PublishDialogFragmentV2 publishDialogFragmentV2 = PublishDialogFragmentV2.this;
                boolean z = false;
                if (publishDialogFragmentV2.f12353t && !publishModel.getCreationId().equals(publishDialogFragmentV2.u)) {
                    publishDialogFragmentV2.f12353t = false;
                    publishDialogFragmentV2.xV();
                }
                if (!publishDialogFragmentV2.y) {
                    if (publishModel.isSingleVideoPublish() && (publishDialogFragmentV2.n.getEditModel() instanceof CreationData) && CreationReviewerExtKt.K0((CreationData) publishDialogFragmentV2.n.getEditModel()) >= ((Number) MLVProgressFromZeroDurationThreshold.LIZ.getValue()).intValue()) {
                        z = true;
                    }
                    publishDialogFragmentV2.z = z;
                    publishDialogFragmentV2.y = true;
                }
                publishDialogFragmentV2.zV(i, publishModel.getCreationId());
                if (AVExternalServiceImpl.LIZ().publishService().isPoiOrderRate(publishModel) && !publishDialogFragmentV2.s) {
                    publishDialogFragmentV2.s = true;
                    if (publishDialogFragmentV2.getContext() != null) {
                        PoiOpenPageServiceImpl.LJIIJJI().LJIIIIZZ(publishDialogFragmentV2.getContext());
                    }
                }
                CancelPublishDialog cancelPublishDialog = PublishDialogFragmentV2.this.q;
                if (cancelPublishDialog != null) {
                    cancelPublishDialog.onProgress(i, publishModel);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult endResult, PublishModel publishModel) {
                String aid;
                PublishDialogFragmentV2 publishDialogFragmentV2 = PublishDialogFragmentV2.this;
                publishDialogFragmentV2.getClass();
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PublishDialogFragment onPublishFinish result:");
                sb.append(endResult);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb));
                if (endResult instanceof C502410JgK) {
                    String creationId = publishModel.getCreationId();
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) endResult).LIZ;
                    c545560LLb.LJIIJ("PublishDialogFragment onSuccess");
                    publishDialogFragmentV2.s = false;
                    publishDialogFragmentV2.f12353t = false;
                    publishDialogFragmentV2.zV(100, creationId);
                    if (publishDialogFragmentV2.wV()) {
                        publishDialogFragmentV2.anim();
                    } else {
                        publishDialogFragmentV2.dismissAllowingStateLoss();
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
                } else {
                    String string = null;
                    if (endResult instanceof C520050KKy) {
                        String creationId2 = publishModel.getCreationId();
                        c545560LLb.LJIIJ("PublishDialogFragment onError");
                        if (AutoRetryController.LJ(creationId2)) {
                            publishDialogFragmentV2.f12353t = true;
                            publishDialogFragmentV2.u = creationId2;
                        } else {
                            publishDialogFragmentV2.f12353t = false;
                            publishDialogFragmentV2.s = false;
                            publishDialogFragmentV2.zV(0, creationId2);
                            if (publishDialogFragmentV2.wV()) {
                                publishDialogFragmentV2.anim();
                            } else {
                                publishDialogFragmentV2.dismissAllowingStateLoss();
                            }
                            PublishProgressFreezeMobHelper publishProgressFreezeMobHelper = publishDialogFragmentV2.C;
                            C2251841CyB c2251841CyB = publishProgressFreezeMobHelper.LJIIIIZZ;
                            PthreadTimer pthreadTimer = c2251841CyB.LIZIZ;
                            if (pthreadTimer != null) {
                                pthreadTimer.cancel();
                            }
                            c2251841CyB.LIZIZ = null;
                            C2251841CyB c2251841CyB2 = publishProgressFreezeMobHelper.LJIIIZ;
                            PthreadTimer pthreadTimer2 = c2251841CyB2.LIZIZ;
                            if (pthreadTimer2 != null) {
                                pthreadTimer2.cancel();
                            }
                            c2251841CyB2.LIZIZ = null;
                            C2251841CyB c2251841CyB3 = publishProgressFreezeMobHelper.LJIIJ;
                            PthreadTimer pthreadTimer3 = c2251841CyB3.LIZIZ;
                            if (pthreadTimer3 != null) {
                                pthreadTimer3.cancel();
                            }
                            c2251841CyB3.LIZIZ = null;
                        }
                        C0LC6 c0lc6 = ((C520050KKy) endResult).LIZ;
                        PublishProgressFreezeMobHelper publishProgressFreezeMobHelper2 = publishDialogFragmentV2.C;
                        String failStageTag = c0lc6.LIZJ;
                        Throwable th = c0lc6.LIZLLL;
                        String faileErrordCode = c0lc6.LIZ;
                        String scene = c0lc6.LIZIZ;
                        publishProgressFreezeMobHelper2.getClass();
                        Intrinsics.checkNotNullParameter(failStageTag, "failStageTag");
                        Intrinsics.checkNotNullParameter(faileErrordCode, "faileErrordCode");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        publishProgressFreezeMobHelper2.LIZLLL = failStageTag;
                        if (th != null) {
                            string = th.toString();
                        }
                        publishProgressFreezeMobHelper2.LJ = string;
                        publishProgressFreezeMobHelper2.LJFF = faileErrordCode;
                        publishProgressFreezeMobHelper2.LJI = scene;
                        C0GHI c0ghi = C0GHI.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("recordFailed,failStageTag:");
                        sb2.append(failStageTag);
                        sb2.append(", failedException:");
                        sb2.append(th);
                        sb2.append(", faileErrordCode:");
                        sb2.append(faileErrordCode);
                        sb2.append(", scene:");
                        sb2.append(scene);
                        C1G59.LJII(c0ghi, "PublishProgressFreezeMobHelper", StringBuilderCache.release(sb2));
                    } else if (endResult instanceof C519560KJb) {
                        PublishProgressFreezeMobHelper publishProgressFreezeMobHelper3 = publishDialogFragmentV2.C;
                        C2251841CyB c2251841CyB4 = publishProgressFreezeMobHelper3.LJIIIIZZ;
                        PthreadTimer pthreadTimer4 = c2251841CyB4.LIZIZ;
                        if (pthreadTimer4 != null) {
                            pthreadTimer4.cancel();
                        }
                        c2251841CyB4.LIZIZ = null;
                        C2251841CyB c2251841CyB5 = publishProgressFreezeMobHelper3.LJIIIZ;
                        PthreadTimer pthreadTimer5 = c2251841CyB5.LIZIZ;
                        if (pthreadTimer5 != null) {
                            pthreadTimer5.cancel();
                        }
                        c2251841CyB5.LIZIZ = null;
                        C2251841CyB c2251841CyB6 = publishProgressFreezeMobHelper3.LJIIJ;
                        PthreadTimer pthreadTimer6 = c2251841CyB6.LIZIZ;
                        if (pthreadTimer6 != null) {
                            pthreadTimer6.cancel();
                        }
                        c2251841CyB6.LIZIZ = null;
                    }
                }
                CancelPublishDialog cancelPublishDialog = publishDialogFragmentV2.q;
                if (cancelPublishDialog != null) {
                    cancelPublishDialog.dismiss();
                }
                CancelPublishDialog cancelPublishDialog2 = PublishDialogFragmentV2.this.q;
                if (cancelPublishDialog2 != null) {
                    cancelPublishDialog2.onFinish(endResult, publishModel);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                if (TextUtils.equals("publish_cancel_finish", str) && (state instanceof C0TLM)) {
                    PublishDialogFragmentV2 publishDialogFragmentV2 = PublishDialogFragmentV2.this;
                    publishDialogFragmentV2.getClass();
                    String creationId = publishModel.getCreationId();
                    C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onCancel");
                    publishDialogFragmentV2.f12353t = true;
                    publishDialogFragmentV2.u = creationId;
                    if (!publishDialogFragmentV2.wV()) {
                        publishDialogFragmentV2.dismissAllowingStateLoss();
                    }
                    CancelPublishDialog cancelPublishDialog = publishDialogFragmentV2.q;
                    if (cancelPublishDialog != null) {
                        cancelPublishDialog.dismiss();
                    }
                }
                CancelPublishDialog cancelPublishDialog2 = PublishDialogFragmentV2.this.q;
                if (cancelPublishDialog2 != null) {
                    cancelPublishDialog2.onStageUpdate(str, state, publishModel, obj);
                }
            }
        };
    }

    public final void xV() {
        List<PublishModel> allPublishModel = this.l.getAllPublishModel();
        ArrayList arrayList = new ArrayList();
        for (PublishModel publishModel : allPublishModel) {
            if (publishModel.getDraft() != null) {
                publishModel.getDraft().LJJIJIIJI();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshImage foreach publishPreviewId: ");
            sb.append(publishModel.getPublishPreviewAid());
            C03I7.LIZ(StringBuilderCache.release(sb));
            if (TextUtils.isEmpty(publishModel.getPublishPreviewAid())) {
                arrayList.add(publishModel);
            }
        }
        int size = this.g.size();
        int size2 = arrayList.size();
        int iMin = Math.min(size, Math.min(size2, 2));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("imagesize=");
        sb2.append(size);
        sb2.append("  pmSize=");
        sb2.append(size2);
        StringBuilderCache.release(sb2);
        if (iMin < size) {
            for (int i = iMin; i < size; i++) {
                ImageView imageView = this.g.get(i);
                imageView.setImageBitmap(null);
                imageView.setTag(null);
                imageView.setAlpha(0.0f);
                imageView.setBackground(null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("imageView.setAlpha(0f) i=");
                sb3.append(i);
                StringBuilderCache.release(sb3);
            }
        }
        for (int i2 = 0; i2 < iMin; i2++) {
            PublishModel publishModel2 = (PublishModel) arrayList.get(i2);
            ImageView imageView2 = this.g.get(i2);
            if (imageView2.getTag() == null || TextUtils.isEmpty((String) imageView2.getTag()) || !((String) imageView2.getTag()).equals(publishModel2.getCreationId())) {
                imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Task.callInBackground(new ACallableS16S0301000_12(this, publishModel2, imageView2, i2, 0));
            }
        }
    }

    public final void anim() {
        if (this.v) {
            return;
        }
        this.v = true;
        ImageView imageView = this.g.get(0);
        float x = imageView.getX();
        float y = imageView.getY();
        ImageView imageView2 = this.g.get(1);
        float x2 = imageView2.getX();
        float y2 = imageView2.getY();
        ImageView imageView3 = this.g.get(2);
        final float x3 = imageView3.getX();
        final float y3 = imageView3.getY();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(y, 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS199S0100000_14(imageView, 35));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(x2, x);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS193S0100000_6(imageView2, 17));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS189S0100000_1(imageView, 258));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(y2, y);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS199S0100000_14(imageView2, 36));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(x3, x2);
        valueAnimatorOfFloat5.addUpdateListener(new AUListenerS193S0100000_6(imageView3, 18));
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(y3, y2);
        valueAnimatorOfFloat6.addUpdateListener(new AUListenerS199S0100000_14(imageView3, 31));
        ValueAnimator valueAnimatorOfFloat7 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat7.addUpdateListener(new AUListenerS189S0100000_1(imageView3, 252));
        ValueAnimator valueAnimatorOfFloat8 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat8.addUpdateListener(new AUListenerS189S0100000_1(imageView, 253));
        AnimatorSet animatorSet = this.k;
        if (animatorSet != null) {
            animatorSet.end();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.k = animatorSet2;
        animatorSet2.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5, valueAnimatorOfFloat6, valueAnimatorOfFloat7, valueAnimatorOfFloat8);
        this.k.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(this.k, new Animator.AnimatorListener() { // from class: X.1Cy8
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
                imageViewRemove.setY(y3);
                this.c.getClass();
                IExternalService orNull = IExternalService.Companion.getOrNull();
                if (orNull != null && orNull.publishService().getAllPublishModel().size() > 0) {
                    PublishDialogFragmentV2 publishDialogFragmentV2 = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getAllPublishModel().size()=");
                    sb.append(orNull.publishService().getAllPublishModel().size());
                    StringBuilderCache.release(sb);
                    publishDialogFragmentV2.getClass();
                    this.c.xV();
                }
                this.c.f.setVisibility(0);
                PublishDialogFragmentV2 publishDialogFragmentV22 = this.c;
                publishDialogFragmentV22.k = null;
                publishDialogFragmentV22.v = false;
                C545560LLb.LIZJ.LJIIJ("PublishDialogFragment anim  end");
            }
        });
        this.k.start();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        AV(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final void attachPublishComponent(BaseComponent<ViewModel> baseComponent) {
        if (baseComponent instanceof InterfaceC2251791Cy6) {
            this.p = (InterfaceC2251791Cy6) baseComponent;
        }
    }

    public final void AV(boolean z) {
        if (getActivity() != null) {
            DialogShowingManager.getInstance(getActivity()).setUploadProgressFragmentShowing(z);
        }
    }

    public final void log(String str) {
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishDialogFragment ");
        sb.append(str);
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            vV(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            vV(this, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof IMainActivity) {
            IMainActivity iMainActivity = (IMainActivity) context;
            this.o = iMainActivity;
            ((LiveData) ((PublishViewModel) C0R63.LIZIZ(this, (FragmentActivity) iMainActivity, null).get(PublishViewModel.class)).a.getValue()).observe(this, new AObserverS274S0100000_48(this, 28));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        C1BN0 mPFTabChangeAbility;
        super.onCreate(bundle);
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PublishDialogFragmentV2_onCreate_mHandler");
        this.x = transmitHandler;
        if (PublishLandingServiceImpl.LJI().LJ() && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
            mPFTabChangeAbility.kf1(new InterfaceC1234520i7b() { // from class: X.1CyA
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String str, C14ED c14ed) {
                    String strFH0;
                    String strCurrentShowTab;
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (bottomTabAbility != null) {
                        strFH0 = bottomTabAbility.fH0();
                    } else {
                        strFH0 = null;
                    }
                    if (topTabAbility != null) {
                        strCurrentShowTab = topTabAbility.currentShowTab();
                    } else {
                        strCurrentShowTab = null;
                    }
                    if ("homepage_home".equals(str)) {
                        this.a.getClass();
                        if (PublishDialogFragmentV2.uV(strCurrentShowTab, null)) {
                            this.a.show();
                            return;
                        } else {
                            this.a.hide();
                            return;
                        }
                    }
                    this.a.getClass();
                    if (PublishDialogFragmentV2.uV(str, strFH0)) {
                        this.a.show();
                    } else {
                        this.a.hide();
                    }
                }
            });
        }
    }

    public PublishDialogFragmentV2(int i) {
        IPublishRetryService iPublishRetryServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPublishRetryService.class, false);
        if (serviceFromMap != null) {
            iPublishRetryServiceLIZ = (IPublishRetryService) serviceFromMap;
        } else {
            iPublishRetryServiceLIZ = PublishRetryServiceImpl.LIZ();
        }
        this.f12352m = iPublishRetryServiceLIZ;
        this.r = 0;
        this.f12353t = false;
        this.u = "";
        this.v = false;
        this.w = -1L;
        this.y = false;
        this.z = false;
        this.A = -1;
        this.B = Pair.create("null", 0);
        this.C = new PublishProgressFreezeMobHelper();
        this.D = new PublishCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.PublishDialogFragmentV2.4
            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public String getTag() {
                return "PublishDialogFragment";
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onNoClickProgress(int i2, PublishModel publishModel) {
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdateV2(String currentStage, float f) {
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStageUpdateV2,  currentStage:,");
                sb.append(currentStage);
                sb.append(" currentStageProgressRate:,");
                sb.append(f);
                C1G59.LIZLLL(c0ghi, "PublishDialogFragmentV2", StringBuilderCache.release(sb));
                PublishProgressFreezeMobHelper publishProgressFreezeMobHelper = PublishDialogFragmentV2.this.C;
                publishProgressFreezeMobHelper.getClass();
                Intrinsics.checkNotNullParameter(currentStage, "currentStage");
                publishProgressFreezeMobHelper.LIZ = currentStage;
                publishProgressFreezeMobHelper.LIZIZ = Integer.valueOf((int) (f * 100));
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onProgress(int i2, PublishModel publishModel) {
                PublishDialogFragmentV2 publishDialogFragmentV2 = PublishDialogFragmentV2.this;
                boolean z = false;
                if (publishDialogFragmentV2.f12353t && !publishModel.getCreationId().equals(publishDialogFragmentV2.u)) {
                    publishDialogFragmentV2.f12353t = false;
                    publishDialogFragmentV2.xV();
                }
                if (!publishDialogFragmentV2.y) {
                    if (publishModel.isSingleVideoPublish() && (publishDialogFragmentV2.n.getEditModel() instanceof CreationData) && CreationReviewerExtKt.K0((CreationData) publishDialogFragmentV2.n.getEditModel()) >= ((Number) MLVProgressFromZeroDurationThreshold.LIZ.getValue()).intValue()) {
                        z = true;
                    }
                    publishDialogFragmentV2.z = z;
                    publishDialogFragmentV2.y = true;
                }
                publishDialogFragmentV2.zV(i2, publishModel.getCreationId());
                if (AVExternalServiceImpl.LIZ().publishService().isPoiOrderRate(publishModel) && !publishDialogFragmentV2.s) {
                    publishDialogFragmentV2.s = true;
                    if (publishDialogFragmentV2.getContext() != null) {
                        PoiOpenPageServiceImpl.LJIIJJI().LJIIIIZZ(publishDialogFragmentV2.getContext());
                    }
                }
                CancelPublishDialog cancelPublishDialog = PublishDialogFragmentV2.this.q;
                if (cancelPublishDialog != null) {
                    cancelPublishDialog.onProgress(i2, publishModel);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onFinish(EndResult endResult, PublishModel publishModel) {
                String aid;
                PublishDialogFragmentV2 publishDialogFragmentV2 = PublishDialogFragmentV2.this;
                publishDialogFragmentV2.getClass();
                C545560LLb c545560LLb = C545560LLb.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PublishDialogFragment onPublishFinish result:");
                sb.append(endResult);
                c545560LLb.LJIIJ(StringBuilderCache.release(sb));
                if (endResult instanceof C502410JgK) {
                    String creationId = publishModel.getCreationId();
                    CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) endResult).LIZ;
                    c545560LLb.LJIIJ("PublishDialogFragment onSuccess");
                    publishDialogFragmentV2.s = false;
                    publishDialogFragmentV2.f12353t = false;
                    publishDialogFragmentV2.zV(100, creationId);
                    if (publishDialogFragmentV2.wV()) {
                        publishDialogFragmentV2.anim();
                    } else {
                        publishDialogFragmentV2.dismissAllowingStateLoss();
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
                } else {
                    String string = null;
                    if (endResult instanceof C520050KKy) {
                        String creationId2 = publishModel.getCreationId();
                        c545560LLb.LJIIJ("PublishDialogFragment onError");
                        if (AutoRetryController.LJ(creationId2)) {
                            publishDialogFragmentV2.f12353t = true;
                            publishDialogFragmentV2.u = creationId2;
                        } else {
                            publishDialogFragmentV2.f12353t = false;
                            publishDialogFragmentV2.s = false;
                            publishDialogFragmentV2.zV(0, creationId2);
                            if (publishDialogFragmentV2.wV()) {
                                publishDialogFragmentV2.anim();
                            } else {
                                publishDialogFragmentV2.dismissAllowingStateLoss();
                            }
                            PublishProgressFreezeMobHelper publishProgressFreezeMobHelper = publishDialogFragmentV2.C;
                            C2251841CyB c2251841CyB = publishProgressFreezeMobHelper.LJIIIIZZ;
                            PthreadTimer pthreadTimer = c2251841CyB.LIZIZ;
                            if (pthreadTimer != null) {
                                pthreadTimer.cancel();
                            }
                            c2251841CyB.LIZIZ = null;
                            C2251841CyB c2251841CyB2 = publishProgressFreezeMobHelper.LJIIIZ;
                            PthreadTimer pthreadTimer2 = c2251841CyB2.LIZIZ;
                            if (pthreadTimer2 != null) {
                                pthreadTimer2.cancel();
                            }
                            c2251841CyB2.LIZIZ = null;
                            C2251841CyB c2251841CyB3 = publishProgressFreezeMobHelper.LJIIJ;
                            PthreadTimer pthreadTimer3 = c2251841CyB3.LIZIZ;
                            if (pthreadTimer3 != null) {
                                pthreadTimer3.cancel();
                            }
                            c2251841CyB3.LIZIZ = null;
                        }
                        C0LC6 c0lc6 = ((C520050KKy) endResult).LIZ;
                        PublishProgressFreezeMobHelper publishProgressFreezeMobHelper2 = publishDialogFragmentV2.C;
                        String failStageTag = c0lc6.LIZJ;
                        Throwable th = c0lc6.LIZLLL;
                        String faileErrordCode = c0lc6.LIZ;
                        String scene = c0lc6.LIZIZ;
                        publishProgressFreezeMobHelper2.getClass();
                        Intrinsics.checkNotNullParameter(failStageTag, "failStageTag");
                        Intrinsics.checkNotNullParameter(faileErrordCode, "faileErrordCode");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        publishProgressFreezeMobHelper2.LIZLLL = failStageTag;
                        if (th != null) {
                            string = th.toString();
                        }
                        publishProgressFreezeMobHelper2.LJ = string;
                        publishProgressFreezeMobHelper2.LJFF = faileErrordCode;
                        publishProgressFreezeMobHelper2.LJI = scene;
                        C0GHI c0ghi = C0GHI.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("recordFailed,failStageTag:");
                        sb2.append(failStageTag);
                        sb2.append(", failedException:");
                        sb2.append(th);
                        sb2.append(", faileErrordCode:");
                        sb2.append(faileErrordCode);
                        sb2.append(", scene:");
                        sb2.append(scene);
                        C1G59.LJII(c0ghi, "PublishProgressFreezeMobHelper", StringBuilderCache.release(sb2));
                    } else if (endResult instanceof C519560KJb) {
                        PublishProgressFreezeMobHelper publishProgressFreezeMobHelper3 = publishDialogFragmentV2.C;
                        C2251841CyB c2251841CyB4 = publishProgressFreezeMobHelper3.LJIIIIZZ;
                        PthreadTimer pthreadTimer4 = c2251841CyB4.LIZIZ;
                        if (pthreadTimer4 != null) {
                            pthreadTimer4.cancel();
                        }
                        c2251841CyB4.LIZIZ = null;
                        C2251841CyB c2251841CyB5 = publishProgressFreezeMobHelper3.LJIIIZ;
                        PthreadTimer pthreadTimer5 = c2251841CyB5.LIZIZ;
                        if (pthreadTimer5 != null) {
                            pthreadTimer5.cancel();
                        }
                        c2251841CyB5.LIZIZ = null;
                        C2251841CyB c2251841CyB6 = publishProgressFreezeMobHelper3.LJIIJ;
                        PthreadTimer pthreadTimer6 = c2251841CyB6.LIZIZ;
                        if (pthreadTimer6 != null) {
                            pthreadTimer6.cancel();
                        }
                        c2251841CyB6.LIZIZ = null;
                    }
                }
                CancelPublishDialog cancelPublishDialog = publishDialogFragmentV2.q;
                if (cancelPublishDialog != null) {
                    cancelPublishDialog.dismiss();
                }
                CancelPublishDialog cancelPublishDialog2 = PublishDialogFragmentV2.this.q;
                if (cancelPublishDialog2 != null) {
                    cancelPublishDialog2.onFinish(endResult, publishModel);
                }
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
            public void onStageUpdate(String str, State state, PublishModel publishModel, Object obj) {
                if (TextUtils.equals("publish_cancel_finish", str) && (state instanceof C0TLM)) {
                    PublishDialogFragmentV2 publishDialogFragmentV2 = PublishDialogFragmentV2.this;
                    publishDialogFragmentV2.getClass();
                    String creationId = publishModel.getCreationId();
                    C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onCancel");
                    publishDialogFragmentV2.f12353t = true;
                    publishDialogFragmentV2.u = creationId;
                    if (!publishDialogFragmentV2.wV()) {
                        publishDialogFragmentV2.dismissAllowingStateLoss();
                    }
                    CancelPublishDialog cancelPublishDialog = publishDialogFragmentV2.q;
                    if (cancelPublishDialog != null) {
                        cancelPublishDialog.dismiss();
                    }
                }
                CancelPublishDialog cancelPublishDialog2 = PublishDialogFragmentV2.this.q;
                if (cancelPublishDialog2 != null) {
                    cancelPublishDialog2.onStageUpdate(str, state, publishModel, obj);
                }
            }
        };
        if (i > 0 && i <= ((Number) MLVPublishProgressStartFromZero.LIZ.getValue()).intValue() && i < 94) {
            this.A = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final void addPublishId(String str) {
        PublishModel publishModel = this.l.getPublishModel(str);
        this.n = publishModel;
        this.C.LIZJ = publishModel;
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishDialogFragmentV2 addPublishId publishModel=");
        sb.append(this.n);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
        if (this.o != null && !TextUtils.isEmpty(str) && this.n != null) {
            CreativeMonitorExperiment.LJII("publishing_toast_show", new AObjectS335S0100000_48(this, 13));
        }
        if (this.n == null) {
            hide();
        }
    }

    public final void updateProgress(int i) {
        int i2;
        if (this.z && (i2 = this.A) > 0) {
            if (i == i2) {
                i = 0;
            } else if (i > i2 && i < 94) {
                i = ((i - i2) * 94) / (94 - i2);
            }
        }
        if (this.c != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateProgress=");
            sb.append(i);
            sb.append("");
            StringBuilderCache.release(sb);
            this.c.setProgress(i);
            TextView textView = this.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i);
            sb2.append("%");
            textView.setText(StringBuilderCache.release(sb2));
            if (isAdded()) {
                TextView textView2 = this.d;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(requireContext().getApplicationContext().getString(R.string.__res_0x7f117221));
                sb3.append(i);
                C1473905j4.LIZ(textView2, StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final void addAndHide(FragmentManager fragmentManager, String str) {
        this.j = fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.y_v_res_0x7f0aa512, this, str);
        fragmentTransactionBeginTransaction.hide(this);
        fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        AV(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addAndHide manager ");
        sb.append(getActivity());
        log(StringBuilderCache.release(sb));
    }

    public static boolean uV(String str, String str2) {
        for (C1BSO c1bso : AVExternalServiceImpl.LIZ().publishService().getAllLandingInfo()) {
            c1bso.getClass();
            if (!TextUtils.isEmpty(str) && c1bso.LIZLLL) {
                if (Intrinsics.areEqual(c1bso.LIZ, "homepage_familiar")) {
                    if (c1bso.LIZJ) {
                        if (C1BSO.LIZ(str, c1bso.LIZIZ) || C1BSO.LIZ(str, c1bso.LIZ) || C1BSO.LIZ(str2, "FAMILIAR")) {
                            return true;
                        }
                    } else if (C1BSO.LIZ(str2, "FAMILIAR") || C1BSO.LIZ(str, c1bso.LIZ)) {
                        return true;
                    }
                } else if (C1BSO.LIZ(str, c1bso.LIZ)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.external.legacy.IPublishDialogFragment
    public final void show(FragmentManager fragmentManager, String str) {
        if (PublishLandingServiceImpl.LJI().LJ()) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (topTabAbility == null || bottomTabAbility == null || !uV(topTabAbility.currentShowTab(true), bottomTabAbility.fH0())) {
                addAndHide(fragmentManager, str);
                return;
            }
        }
        this.j = fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.y_v_res_0x7f0aa512, this, str);
        if (!isVisible()) {
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_top, R.anim.slide_out_bottom);
        }
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        AV(true);
        if (this.w == -1) {
            this.w = System.currentTimeMillis();
        }
    }

    public static void vV(PublishDialogFragmentV2 publishDialogFragmentV2, View view) {
        String simpleName;
        if (publishDialogFragmentV2.o != null && publishDialogFragmentV2.n != null) {
            CreativeMonitorExperiment.LJII("click_publishing_toast", new AObjectS335S0100000_48(publishDialogFragmentV2, 12));
            long jCurrentTimeMillis = System.currentTimeMillis() - publishDialogFragmentV2.w;
            if (publishDialogFragmentV2.q == null) {
                publishDialogFragmentV2.q = CancelPublishDialog.get(PublishScheduler.getFirstNotPreviewPublishId());
            }
            publishDialogFragmentV2.x.postDelayed(new ARunnableS384S0100000_48(publishDialogFragmentV2, 22), 500L);
            AutoRetryMob.LIZLLL(jCurrentTimeMillis, publishDialogFragmentV2.n);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(publishDialogFragmentV2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub9", "com_ss_android_ugc_aweme_shortvideo_PublishDialogFragmentV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
        ViewCompat.setAccessibilityDelegate(this.e, new AccessibilityDelegateCompat() { // from class: X.0m1n
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                super.onInitializeAccessibilityNodeInfo(view2, accessibilityNodeInfoCompat);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a.getString(R.string.__res_0x7f117221));
                sb.append(this.a.r);
                view2.setContentDescription(StringBuilderCache.release(sb));
                accessibilityNodeInfoCompat.setClassName(Button.class.getName());
            }
        });
        AV(true);
        if (!IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
            this.f.setLayoutInflater(LayoutInflater.from(requireContext()).cloneInContext(new C458550Hrm(requireActivity())));
        }
        View viewInflate = this.f.inflate();
        CircularProgressView circularProgressView = (CircularProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kf__res_0x7f0a4712);
        this.c = circularProgressView;
        circularProgressView.setIndeterminate(false);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.progress);
        updateProgress(this.r);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v6t);
    }

    public final void zV(int i, String str) {
        TextView textView;
        String str2;
        int iIntValue;
        if (this.f12353t && this.r > i) {
            if (PublishProgressOpt.LIZ().getPublishRetryOpt()) {
                if (this.h != null) {
                    String publishRetryNotice = PublishProgressOpt.LIZ().getPublishRetryNotice();
                    if (!TextUtils.isEmpty(publishRetryNotice)) {
                        this.h.setText(publishRetryNotice);
                        this.h.setVisibility(0);
                        this.h.setTag(str);
                    }
                }
                int maxResetProgressCount = PublishProgressOpt.LIZ().getMaxResetProgressCount();
                if (maxResetProgressCount > 0) {
                    if (TextUtils.equals(this.B.first, str)) {
                        iIntValue = this.B.second.intValue();
                        if (iIntValue >= maxResetProgressCount) {
                            return;
                        }
                    } else {
                        iIntValue = 0;
                    }
                    this.B = Pair.create(str, Integer.valueOf(iIntValue + 1));
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (PublishProgressOpt.LIZ().getPublishRetryOpt()) {
            if (!TextUtils.isEmpty(PublishProgressOpt.LIZ().getPublishRetryNotice()) && (textView = this.h) != null) {
                if (textView.getTag() instanceof String) {
                    str2 = (String) this.h.getTag();
                } else {
                    str2 = "";
                }
                if (i >= 100 || !TextUtils.equals(str, str2)) {
                    this.h.setVisibility(8);
                    this.h.setTag(null);
                }
            }
            if (PublishProgressOpt.LIZ().getMaxResetProgressCount() > 0 && !TextUtils.equals(this.B.first, str)) {
                this.B = Pair.create(str, 0);
            }
        }
        this.r = i;
        updateProgress(i);
        PublishProgressFreezeMobHelper publishProgressFreezeMobHelper = this.C;
        if (i > publishProgressFreezeMobHelper.LJII) {
            publishProgressFreezeMobHelper.LJII = i;
            if (i == 100) {
                C2251841CyB c2251841CyB = publishProgressFreezeMobHelper.LJIIIIZZ;
                PthreadTimer pthreadTimer = c2251841CyB.LIZIZ;
                if (pthreadTimer != null) {
                    pthreadTimer.cancel();
                }
                c2251841CyB.LIZIZ = null;
                C2251841CyB c2251841CyB2 = publishProgressFreezeMobHelper.LJIIIZ;
                PthreadTimer pthreadTimer2 = c2251841CyB2.LIZIZ;
                if (pthreadTimer2 != null) {
                    pthreadTimer2.cancel();
                }
                c2251841CyB2.LIZIZ = null;
                C2251841CyB c2251841CyB3 = publishProgressFreezeMobHelper.LJIIJ;
                PthreadTimer pthreadTimer3 = c2251841CyB3.LIZIZ;
                if (pthreadTimer3 != null) {
                    pthreadTimer3.cancel();
                }
                c2251841CyB3.LIZIZ = null;
            } else {
                publishProgressFreezeMobHelper.LIZ(publishProgressFreezeMobHelper.LJIIIIZZ, publishProgressFreezeMobHelper.LIZ, publishProgressFreezeMobHelper.LIZIZ, i, publishProgressFreezeMobHelper.LIZJ);
                publishProgressFreezeMobHelper.LIZ(publishProgressFreezeMobHelper.LJIIIZ, publishProgressFreezeMobHelper.LIZ, publishProgressFreezeMobHelper.LIZIZ, i, publishProgressFreezeMobHelper.LIZJ);
                publishProgressFreezeMobHelper.LIZ(publishProgressFreezeMobHelper.LJIIJ, publishProgressFreezeMobHelper.LIZ, publishProgressFreezeMobHelper.LIZIZ, i, publishProgressFreezeMobHelper.LIZJ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress: display=");
        sb.append(i);
        log(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C545560LLb.LIZJ.LJIIJ("PublishDialogFragment onCreateView");
        if (!IaCCreativeTools.get().getIntegration_control().getTools_plugin().getInternal()) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater.cloneInContext(new C458550Hrm(requireContext())), R.layout.__res_0x7f0d12a6, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d12a6, viewGroup, false);
    }
}
