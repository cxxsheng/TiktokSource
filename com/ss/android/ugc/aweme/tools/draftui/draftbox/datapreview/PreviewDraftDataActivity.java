package com.ss.android.ugc.aweme.tools.draftui.draftbox.datapreview;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1301720jrz;
import X.C1374160lkp;
import X.C1883160yzn;
import X.C1FEY;
import X.C2268221DjV;
import X.C429090GlM;
import X.C757880ThP;
import X.InterfaceC1900860zSL;
import X.InterfaceC679930Qey;
import Y.AActionS575S0100000_9;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS97S0100000_9;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationQueueServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.draft.repository.DraftRepositoryUtilsKt;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.feedback.DraftFeedbackHelper;
import com.ss.android.ugc.aweme.upload.UploadScene;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.view.JsonRecyclerView;
import com.ss.android.ugc.tools.view.widget.DoubleColorBallAnimationView;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PreviewDraftDataActivity extends AppCompatActivity {
    public static final File i;
    public String a;
    public AwemeDraft b;
    public String c;
    public String d;
    public String e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 299));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 298));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 300));

    public final JsonRecyclerView W3() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (JsonRecyclerView) value;
    }

    static {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(C2268221DjV.LIZIZ());
        Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
        i = FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "drafts_trans_log");
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (W3().getVisibility() == 0) {
            W3().setVisibility(8);
        } else {
            super.onBackPressed();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((DoubleColorBallAnimationView) value).setVisibility(8);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dra.dra4.datapreview.PreviewDraftDataActivity", "com_ss_android_ugc_aweme_tools_draftui_draftbox_datapreview_PreviewDraftDataActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.dra.dra4.datapreview.PreviewDraftDataActivity", "com_ss_android_ugc_aweme_tools_draftui_draftbox_datapreview_PreviewDraftDataActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final String X3() {
        File file = i;
        file.mkdirs();
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        String str = C1FEY.LJFF;
        sb.append(str);
        sb.append(this.a);
        sb.append("/trans2ios_content.json");
        arrayList.add(TuplesKt.to(new File(StringBuilderCache.release(sb)), "trans_file"));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(this.a);
        sb2.append("/receive_content.json");
        arrayList.add(TuplesKt.to(new File(StringBuilderCache.release(sb2)), "receive_file"));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C2268221DjV.LIZ().LIZ().getFileProvider().LIZJ(null));
        sb3.append("draft_trans_log.txt");
        arrayList.add(TuplesKt.to(new File(StringBuilderCache.release(sb3)), "trans_log"));
        File file2 = C757880ThP.LIZ;
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        String strLIZLLL = C757880ThP.LIZLLL(path, arrayList);
        if (strLIZLLL == null) {
            return "";
        }
        return strLIZLLL;
    }

    public final void modifyDraft(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1301720jrz.LIZLLL(new ALambdaS840S0100000_9(this, 301));
    }

    public final void showDraftData(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        W3().LJIJJLI(this.c);
        W3().setVisibility(0);
    }

    public final void uploadDraft(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String str = DraftFeedbackHelper.LIZ;
        AwemeDraft awemeDraft = this.b;
        Intrinsics.checkNotNull(awemeDraft);
        DraftFeedbackHelper.LIZIZ(this, SetsKt__SetsJVMKt.setOf(awemeDraft), new ALambdaS893S0100000_9(this, 744));
    }

    public final void deleteDataTxt(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        File file = new File(C1FEY.LIZIZ, "data.txt");
        if (file.exists()) {
            if (!GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                CreativeStyleToastFactory.LIZJ(this, "data.txt 删除失败");
                return;
            } else {
                CreativeStyleToastFactory.LIZJ(this, "data.txt 删除成功");
                return;
            }
        }
        CreativeStyleToastFactory.LIZJ(this, "data.txt 不存在");
    }

    public final void showReceivedData(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String str = this.e;
        if (str != null && str.length() != 0) {
            W3().LJIJJLI(this.e);
            W3().setVisibility(0);
        } else {
            CreativeStyleToastFactory.LIZJ(this, "no received data");
        }
    }

    public final void showTransData(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        String str = this.d;
        if (str != null && str.length() != 0) {
            W3().LJIJJLI(this.d);
            W3().setVisibility(0);
        } else {
            CreativeStyleToastFactory.LIZJ(this, "no trans data");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = PreviewDraftDataActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00ee);
        String stringExtra = getIntent().getStringExtra("extra_key_creation_id");
        this.a = stringExtra;
        if (stringExtra != null && stringExtra.length() != 0) {
            Object value = this.h.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((DoubleColorBallAnimationView) value).setVisibility(0);
            String str = this.a;
            Intrinsics.checkNotNull(str);
            C1301720jrz.LIZLLL(new ALambdaS138S1200000_9(str, (String) this, (PreviewDraftDataActivity) new ALambdaS893S0100000_9(this, 743), (Function1<? super AwemeDraft, Unit>) 8));
            W3().setScaleEnable(true);
            return;
        }
        CreativeStyleToastFactory.LIZJ(this, "creation id is null");
        finish();
    }

    public final void updateAIGCDraft(View v) {
        String strLJJIJIIJI;
        Intrinsics.checkNotNullParameter(v, "v");
        AICreationQueueServiceImpl aICreationQueueServiceImplLJJLIL = C2268221DjV.LIZ().LJJLIL();
        AwemeDraft awemeDraft = this.b;
        if (awemeDraft == null || (strLJJIJIIJI = awemeDraft.LJJIJIIJI()) == null) {
            strLJJIJIIJI = "";
        }
        AICreationTaskInfo aICreationTaskInfoByDraftId = aICreationQueueServiceImplLJJLIL.getAICreationTaskInfoByDraftId(strLJJIJIIJI);
        if (aICreationTaskInfoByDraftId == null) {
            return;
        }
        if (aICreationTaskInfoByDraftId.getTaskStatus() == -1) {
            aICreationTaskInfoByDraftId.LJFF(1, true);
        } else if (aICreationTaskInfoByDraftId.getTaskStatus() == 4 || aICreationTaskInfoByDraftId.getTaskStatus() == 5) {
            aICreationTaskInfoByDraftId.setTaskStatus(3);
        }
        aICreationQueueServiceImplLJJLIL.showInnerPushFromPopView(this, 0, CollectionsKt__CollectionsJVMKt.listOf(aICreationTaskInfoByDraftId));
    }

    public final void uploadTransLog(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        final ALambdaS893S0100000_9 aLambdaS893S0100000_9 = new ALambdaS893S0100000_9(this, 745);
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(atomicBoolean, 4210);
        C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
        c1883160yzn.LJII = aCListenerS40S0100000_2;
        c1883160yzn.LIZIZ = true;
        creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
        final InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(this, 1006, creativeStyleProgressBuilder);
        interfaceC679930QeyLIZ.show();
        Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.datapreview.PreviewDraftDataActivity.uploadTransLog.2
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<String> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (NetworkUtils.isNetworkAvailable(PreviewDraftDataActivity.this)) {
                    final Disposable disposableLJ = DraftRepositoryUtilsKt.LJ(new ALambdaS893S0100000_9(interfaceC679930QeyLIZ, 746), 60L, 0.75d, new ALambdaS840S0100000_9(it, (SingleEmitter<C429090GlM>) 302));
                    DraftMonitorLog.LIZIZ("[Feedback] package...");
                    try {
                        String strX3 = PreviewDraftDataActivity.this.X3();
                        DraftMonitorLog.LIZIZ("[Feedback] upload...");
                        UploadScene uploadScene = UploadScene.SmartStickPoint;
                        final AtomicBoolean atomicBoolean2 = atomicBoolean;
                        final Function1<String, Unit> function1 = aLambdaS893S0100000_9;
                        C1374160lkp.LIZ(new InterfaceC1900860zSL() { // from class: X.0GjG
                            @Override // X.InterfaceC1900860zSL
                            public final void LIZ(Throwable th) {
                                DraftMonitorLog.LIZIZ("[Feedback] upload error!");
                                disposableLJ.dispose();
                                SingleEmitter<String> singleEmitter = it;
                                if (th == null) {
                                    th = new NullPointerException();
                                }
                                singleEmitter.tryOnError(th);
                            }

                            @Override // X.InterfaceC1900860zSL
                            public final void onSuccess(String tokenKey) {
                                Intrinsics.checkNotNullParameter(tokenKey, "tokenKey");
                                if (atomicBoolean2.get()) {
                                    it.tryOnError(new CancellationException());
                                    return;
                                }
                                disposableLJ.dispose();
                                Function1<String, Unit> function12 = function1;
                                if (function12 != null) {
                                    function12.invoke(tokenKey);
                                }
                                it.onSuccess(tokenKey);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[Feedback] upload success: tokenKey = ");
                                sb.append(tokenKey);
                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                            }
                        }, uploadScene, strX3, AFLambdaS362S0000000_9.get$arr$(569));
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra4.datapreview.PreviewDraftDataActivity$uploadTransLog$2", "sub1", "java/lang/Exception", ProfileManager.VERSION);
                        throw new DraftFeedbackHelper.PackageException(e);
                    }
                }
                throw new DraftFeedbackHelper.NetworkNotAvailableException();
            }
        }).subscribeOn(Schedulers.io()).doFinally(new Action() { // from class: X.0GjR
            @Override // io.reactivex.functions.Action
            public final void run() {
                File file = C757880ThP.LIZ;
                FileHelper.LJIJ(C757880ThP.LIZ);
            }
        }).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS575S0100000_9(interfaceC679930QeyLIZ, 9)).subscribe(new AConsumerS97S0100000_9((Function1) AFLambdaS362S0000000_9.get$arr$(462), 88), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 747), 88));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PreviewDraftDataActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
