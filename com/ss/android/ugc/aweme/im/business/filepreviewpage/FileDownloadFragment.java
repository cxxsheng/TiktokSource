package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.C0L1D;
import X.C525220Kc1;
import X.C536110Kta;
import X.C536120Ktb;
import X.InterfaceC1834940xk1;
import Y.ACListenerS247S0200000_12;
import Y.ACListenerS25S0200000_12;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.SettingsFileMessageConfig;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileDownloadFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes5.dex */
public final class FileDownloadFragment extends Fragment implements InterfaceC1834940xk1, SceneInterface {
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public C536110Kta f;
    public WeakReference<DuxAlertDialog> g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/filepreviewpage/FileDownloadFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FileDownloadFragment";
    }

    public final MutableStateFlow<FileDownloader.Downloader> uV() {
        return (MutableStateFlow) this.e.getValue();
    }

    public final FileContent vV() {
        return (FileContent) this.c.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        DuxAlertDialog duxAlertDialog = this.g.get();
        if (duxAlertDialog != null) {
            duxAlertDialog.cancel();
        }
    }

    public FileDownloadFragment() {
        super(R.layout.__res_0x7f0d128c);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 113));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 114));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 112));
        this.g = new WeakReference<>(null);
    }

    @Override // X.InterfaceC1834940xk1
    public final boolean jN() {
        FileDownloader.Downloader value = uV().getValue();
        FragmentActivity activity = getActivity();
        if (activity == null || !(value.LIZIZ.getValue() instanceof C525220Kc1)) {
            return false;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activity);
        duxAlertDialogBuilder.title(R.string.__res_0x7f113fbb);
        duxAlertDialogBuilder.message(R.string.__res_0x7f113fba);
        duxAlertDialogBuilder.horizontalButton();
        DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113fb8, new DialogInterface.OnClickListener() { // from class: X.0Kte
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f113fb9, new ACListenerS247S0200000_12(value, activity, 4), (ButtonStyleController.TextColorType) null, 4, (Object) null);
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        this.g = new WeakReference<>(duxAlertDialogBuild);
        return true;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.FileDownloadFragment$onViewCreated$2", f = "FileDownloadFragment.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.filepreviewpage.FileDownloadFragment$onViewCreated$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileDownloadFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                Flow flowTransformLatest = FlowKt.transformLatest(FileDownloadFragment.this.uV(), new FileDownloadFragment$onViewCreated$2$invokeSuspend$$inlined$flatMapLatest$1(null));
                final FileDownloadFragment fileDownloadFragment = FileDownloadFragment.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0KtZ
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        FilePreviewActivity filePreviewActivity;
                        AbstractC525330KcC c525340KcD;
                        DuxButton duxButton;
                        DuxButton duxButton2;
                        DmtTextView dmtTextView;
                        DuxButton duxButton3;
                        DuxButton duxButton4;
                        DmtTextView dmtTextView2;
                        ProgressBar progressBar;
                        DuxButton duxButton5;
                        DuxButton duxButton6;
                        DmtTextView dmtTextView3;
                        ProgressBar progressBar2;
                        ProgressBar progressBar3;
                        DuxButton duxButton7;
                        DuxButton duxButton8;
                        DmtTextView dmtTextView4;
                        ProgressBar progressBar4;
                        ProgressBar progressBar5;
                        DuxButton duxButton9;
                        DuxButton duxButton10;
                        DmtTextView dmtTextView5;
                        ProgressBar progressBar6;
                        ProgressBar progressBar7;
                        DuxButton duxButton11;
                        DuxButton duxButton12;
                        DmtTextView dmtTextView6;
                        ProgressBar progressBar8;
                        DuxButton duxButton13;
                        DuxButton duxButton14;
                        DmtTextView dmtTextView7;
                        DuxButton duxButton15;
                        DuxButton duxButton16;
                        DmtTextView dmtTextView8;
                        ProgressBar progressBar9;
                        AbstractC525240Kc3 abstractC525240Kc3 = (AbstractC525240Kc3) obj2;
                        if (abstractC525240Kc3 instanceof C525260Kc5) {
                            FileDownloadFragment fileDownloadFragment2 = fileDownloadFragment;
                            C536110Kta c536110Kta = fileDownloadFragment2.f;
                            if (c536110Kta != null && (progressBar9 = c536110Kta.LIZLLL) != null) {
                                C1707880uR5.LIZIZ(progressBar9);
                            }
                            C536110Kta c536110Kta2 = fileDownloadFragment2.f;
                            if (c536110Kta2 != null && (dmtTextView8 = c536110Kta2.LJ) != null) {
                                C1707880uR5.LIZIZ(dmtTextView8);
                            }
                            C536110Kta c536110Kta3 = fileDownloadFragment2.f;
                            if (c536110Kta3 != null && (duxButton16 = c536110Kta3.LJFF) != null) {
                                C1707880uR5.LJI(duxButton16);
                            }
                            C536110Kta c536110Kta4 = fileDownloadFragment2.f;
                            if (c536110Kta4 != null && (duxButton15 = c536110Kta4.LJI) != null) {
                                C1707880uR5.LIZIZ(duxButton15);
                            }
                            C536110Kta c536110Kta5 = fileDownloadFragment2.f;
                            if (c536110Kta5 != null && (dmtTextView7 = c536110Kta5.LIZJ) != null) {
                                dmtTextView7.setText(C0L1D.LIZLLL(fileDownloadFragment2.vV().getFileSize()));
                            }
                            C536110Kta c536110Kta6 = fileDownloadFragment2.f;
                            if (c536110Kta6 != null && (duxButton14 = c536110Kta6.LJFF) != null) {
                                duxButton14.setText(R.string.__res_0x7f113fbf);
                            }
                            C536110Kta c536110Kta7 = fileDownloadFragment2.f;
                            if (c536110Kta7 != null && (duxButton13 = c536110Kta7.LJFF) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton13, new ACListenerS25S0200000_12(duxButton13, fileDownloadFragment2, 11));
                            }
                        } else {
                            String string = null;
                            if (abstractC525240Kc3 instanceof C525220Kc1) {
                                FileDownloadFragment fileDownloadFragment3 = fileDownloadFragment;
                                int i2 = ((C525220Kc1) abstractC525240Kc3).LIZ;
                                C536110Kta c536110Kta8 = fileDownloadFragment3.f;
                                if (c536110Kta8 != null && (progressBar8 = c536110Kta8.LIZLLL) != null) {
                                    C1707880uR5.LJI(progressBar8);
                                }
                                C536110Kta c536110Kta9 = fileDownloadFragment3.f;
                                if (c536110Kta9 != null && (dmtTextView6 = c536110Kta9.LJ) != null) {
                                    C1707880uR5.LIZIZ(dmtTextView6);
                                }
                                C536110Kta c536110Kta10 = fileDownloadFragment3.f;
                                if (c536110Kta10 != null && (duxButton12 = c536110Kta10.LJFF) != null) {
                                    C1707880uR5.LIZIZ(duxButton12);
                                }
                                C536110Kta c536110Kta11 = fileDownloadFragment3.f;
                                if (c536110Kta11 != null && (duxButton11 = c536110Kta11.LJI) != null) {
                                    C1707880uR5.LJI(duxButton11);
                                }
                                C536110Kta c536110Kta12 = fileDownloadFragment3.f;
                                if (c536110Kta12 != null && (progressBar7 = c536110Kta12.LIZLLL) != null) {
                                    progressBar7.setAlpha(1.0f);
                                }
                                if (Build.VERSION.SDK_INT >= 24) {
                                    C536110Kta c536110Kta13 = fileDownloadFragment3.f;
                                    if (c536110Kta13 != null && (progressBar6 = c536110Kta13.LIZLLL) != null) {
                                        progressBar6.setProgress(i2, true);
                                    }
                                } else {
                                    C536110Kta c536110Kta14 = fileDownloadFragment3.f;
                                    if (c536110Kta14 != null && (progressBar5 = c536110Kta14.LIZLLL) != null) {
                                        progressBar5.setProgress(i2);
                                    }
                                }
                                C536110Kta c536110Kta15 = fileDownloadFragment3.f;
                                if (c536110Kta15 != null && (dmtTextView5 = c536110Kta15.LIZJ) != null) {
                                    FragmentActivity activity = fileDownloadFragment3.getActivity();
                                    if (activity != null) {
                                        string = activity.getString(R.string.__res_0x7f113fc0, C0L1D.LIZ(i2, fileDownloadFragment3.vV().getFileSize()));
                                    }
                                    dmtTextView5.setText(string);
                                }
                                C536110Kta c536110Kta16 = fileDownloadFragment3.f;
                                if (c536110Kta16 != null && (duxButton10 = c536110Kta16.LJI) != null) {
                                    duxButton10.setText(R.string.__res_0x7f113fbc);
                                }
                                C536110Kta c536110Kta17 = fileDownloadFragment3.f;
                                if (c536110Kta17 != null && (duxButton9 = c536110Kta17.LJI) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton9, new ACListenerS25S0200000_12(duxButton9, fileDownloadFragment3, 9));
                                }
                            } else if (abstractC525240Kc3 instanceof C525210Kc0) {
                                FileDownloadFragment fileDownloadFragment4 = fileDownloadFragment;
                                int i3 = ((C525210Kc0) abstractC525240Kc3).LIZ;
                                C536110Kta c536110Kta18 = fileDownloadFragment4.f;
                                if (c536110Kta18 != null && (progressBar4 = c536110Kta18.LIZLLL) != null) {
                                    C1707880uR5.LJI(progressBar4);
                                }
                                C536110Kta c536110Kta19 = fileDownloadFragment4.f;
                                if (c536110Kta19 != null && (dmtTextView4 = c536110Kta19.LJ) != null) {
                                    C1707880uR5.LIZIZ(dmtTextView4);
                                }
                                C536110Kta c536110Kta20 = fileDownloadFragment4.f;
                                if (c536110Kta20 != null && (duxButton8 = c536110Kta20.LJFF) != null) {
                                    C1707880uR5.LIZIZ(duxButton8);
                                }
                                C536110Kta c536110Kta21 = fileDownloadFragment4.f;
                                if (c536110Kta21 != null && (duxButton7 = c536110Kta21.LJI) != null) {
                                    C1707880uR5.LJI(duxButton7);
                                }
                                C536110Kta c536110Kta22 = fileDownloadFragment4.f;
                                if (c536110Kta22 != null && (progressBar3 = c536110Kta22.LIZLLL) != null) {
                                    progressBar3.setAlpha(0.3f);
                                }
                                C536110Kta c536110Kta23 = fileDownloadFragment4.f;
                                if (c536110Kta23 != null && (progressBar2 = c536110Kta23.LIZLLL) != null) {
                                    progressBar2.setProgress(i3);
                                }
                                C536110Kta c536110Kta24 = fileDownloadFragment4.f;
                                if (c536110Kta24 != null && (dmtTextView3 = c536110Kta24.LIZJ) != null) {
                                    FragmentActivity activity2 = fileDownloadFragment4.getActivity();
                                    if (activity2 != null) {
                                        string = activity2.getString(R.string.__res_0x7f113fc1, C0L1D.LIZ(i3, fileDownloadFragment4.vV().getFileSize()));
                                    }
                                    dmtTextView3.setText(string);
                                }
                                C536110Kta c536110Kta25 = fileDownloadFragment4.f;
                                if (c536110Kta25 != null && (duxButton6 = c536110Kta25.LJI) != null) {
                                    duxButton6.setText(R.string.__res_0x7f113fbd);
                                }
                                C536110Kta c536110Kta26 = fileDownloadFragment4.f;
                                if (c536110Kta26 != null && (duxButton5 = c536110Kta26.LJI) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton5, new ACListenerS25S0200000_12(duxButton5, fileDownloadFragment4, 12));
                                }
                            } else if (abstractC525240Kc3 instanceof C525230Kc2) {
                                FileDownloadFragment fileDownloadFragment5 = fileDownloadFragment;
                                C536110Kta c536110Kta27 = fileDownloadFragment5.f;
                                if (c536110Kta27 != null && (progressBar = c536110Kta27.LIZLLL) != null) {
                                    C1707880uR5.LIZIZ(progressBar);
                                }
                                C536110Kta c536110Kta28 = fileDownloadFragment5.f;
                                if (c536110Kta28 != null && (dmtTextView2 = c536110Kta28.LJ) != null) {
                                    C1707880uR5.LJI(dmtTextView2);
                                }
                                C536110Kta c536110Kta29 = fileDownloadFragment5.f;
                                if (c536110Kta29 != null && (duxButton4 = c536110Kta29.LJFF) != null) {
                                    C1707880uR5.LIZIZ(duxButton4);
                                }
                                C536110Kta c536110Kta30 = fileDownloadFragment5.f;
                                if (c536110Kta30 != null && (duxButton3 = c536110Kta30.LJI) != null) {
                                    C1707880uR5.LJI(duxButton3);
                                }
                                C536110Kta c536110Kta31 = fileDownloadFragment5.f;
                                if (c536110Kta31 != null && (dmtTextView = c536110Kta31.LJ) != null) {
                                    dmtTextView.setText(R.string.__res_0x7f113fc5);
                                }
                                C536110Kta c536110Kta32 = fileDownloadFragment5.f;
                                if (c536110Kta32 != null && (duxButton2 = c536110Kta32.LJI) != null) {
                                    duxButton2.setText(R.string.__res_0x7f113fbe);
                                }
                                C536110Kta c536110Kta33 = fileDownloadFragment5.f;
                                if (c536110Kta33 != null && (duxButton = c536110Kta33.LJI) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS25S0200000_12(duxButton, fileDownloadFragment5, 10));
                                }
                            } else if (abstractC525240Kc3 instanceof C525250Kc4) {
                                FragmentActivity activity3 = fileDownloadFragment.getActivity();
                                if ((activity3 instanceof FilePreviewActivity) && (filePreviewActivity = (FilePreviewActivity) activity3) != null) {
                                    if (CollectionsKt___CollectionsKt.contains(SettingsFileMessageConfig.LIZ().LJ(), fileDownloadFragment.vV().getFormat())) {
                                        c525340KcD = new C525350KcE(fileDownloadFragment.vV(), ((C525250Kc4) abstractC525240Kc3).LIZ);
                                    } else {
                                        c525340KcD = new C525340KcD(fileDownloadFragment.vV(), ((C525250Kc4) abstractC525240Kc3).LIZ);
                                    }
                                    filePreviewActivity.c4(c525340KcD);
                                }
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowTransformLatest.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FileNameTextView fileNameTextView;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = C536120Ktb.LIZ(view);
        FileContent fileContentVV = vV();
        C536110Kta c536110Kta = this.f;
        if (c536110Kta != null && (imageView = c536110Kta.LIZ) != null) {
            imageView.setImageResource(C0L1D.LIZJ(fileContentVV));
        }
        C536110Kta c536110Kta2 = this.f;
        if (c536110Kta2 != null && (fileNameTextView = c536110Kta2.LIZIZ) != null) {
            fileNameTextView.setText(fileContentVV.getName());
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass2(null), 3, null);
    }
}
