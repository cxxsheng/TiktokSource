package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.C0L1D;
import X.C525340KcD;
import X.C536210Ktk;
import X.C536220Ktl;
import Y.ACListenerS25S0200000_12;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.IReaderViewProxy;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class FilePreviewFragment extends Fragment implements SceneInterface {
    public final Lazy c;
    public final Lazy d;
    public C536210Ktk e;
    public IReaderViewProxy f;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/filepreviewpage/FilePreviewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FilePreviewFragment";
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PageStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PageStatus[] $VALUES;
        public static final PageStatus NeedPassword;
        public static final PageStatus PluginLoading;
        public static final PageStatus Preview;

        public static EnumEntries<PageStatus> getEntries() {
            return $ENTRIES;
        }

        public static PageStatus[] values() {
            return (PageStatus[]) $VALUES.clone();
        }

        static {
            PageStatus pageStatus = new PageStatus("PluginLoading", 0);
            PluginLoading = pageStatus;
            PageStatus pageStatus2 = new PageStatus("NeedPassword", 1);
            NeedPassword = pageStatus2;
            PageStatus pageStatus3 = new PageStatus("Preview", 2);
            Preview = pageStatus3;
            PageStatus[] pageStatusArr = {pageStatus, pageStatus2, pageStatus3};
            $VALUES = pageStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageStatusArr);
        }

        public static PageStatus valueOf(String str) {
            return (PageStatus) Enum.valueOf(PageStatus.class, str);
        }

        public PageStatus(String str, int i) {
        }
    }

    public FilePreviewFragment() {
        super(R.layout.__res_0x7f0d128d);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 115));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 116));
    }

    public final void vV(PageStatus pageStatus) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ConstraintLayout constraintLayout;
        RelativeLayout relativeLayout;
        ConstraintLayout constraintLayout2;
        RelativeLayout relativeLayout2;
        ConstraintLayout constraintLayout3;
        RelativeLayout relativeLayout3;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fnp)) != null) {
            int i = C536220Ktl.LIZ[pageStatus.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        C536210Ktk c536210Ktk = this.e;
                        if (c536210Ktk != null && (relativeLayout3 = c536210Ktk.LIZJ) != null) {
                            relativeLayout3.setVisibility(8);
                        }
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                        C536210Ktk c536210Ktk2 = this.e;
                        if (c536210Ktk2 != null && (constraintLayout3 = c536210Ktk2.LJ) != null) {
                            constraintLayout3.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                C536210Ktk c536210Ktk3 = this.e;
                if (c536210Ktk3 != null && (relativeLayout2 = c536210Ktk3.LIZJ) != null) {
                    relativeLayout2.setVisibility(8);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                C536210Ktk c536210Ktk4 = this.e;
                if (c536210Ktk4 == null || (constraintLayout2 = c536210Ktk4.LJ) == null) {
                    return;
                }
                constraintLayout2.setVisibility(0);
                return;
            }
            C536210Ktk c536210Ktk5 = this.e;
            if (c536210Ktk5 != null && (relativeLayout = c536210Ktk5.LIZJ) != null) {
                relativeLayout.setVisibility(0);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            C536210Ktk c536210Ktk6 = this.e;
            if (c536210Ktk6 == null || (constraintLayout = c536210Ktk6.LJ) == null) {
                return;
            }
            constraintLayout.setVisibility(8);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment$onViewCreated$1", f = "FilePreviewFragment.kt", i = {}, l = {49}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment$onViewCreated$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FilePreviewActivity $filePreviewActivity;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FilePreviewActivity filePreviewActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$filePreviewActivity = filePreviewActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = FilePreviewFragment.this.new AnonymousClass1(this.$filePreviewActivity, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LinearLayout linearLayout;
            RecyclerView recyclerView;
            Object objAwait = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(objAwait);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(objAwait);
                Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, CoroutineStart.UNDISPATCHED, new FilePreviewFragment$onViewCreated$1$deferred$1(FilePreviewFragment.this, null), 1, null);
                if (!deferredAsync$default.isCompleted()) {
                    IMLog.i("FilePreviewFragment", "plugin loading");
                    FilePreviewFragment.this.vV(PageStatus.PluginLoading);
                }
                this.label = 1;
                objAwait = deferredAsync$default.await(this);
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            IReaderViewProxy iReaderViewProxy = (IReaderViewProxy) objAwait;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("plugin loaded ");
            sb.append(iReaderViewProxy);
            IMLog.i("FilePreviewFragment", StringBuilderCache.release(sb));
            FilePreviewFragment.this.f = iReaderViewProxy;
            if (iReaderViewProxy == null) {
                IMLog.e("FilePreviewFragment", "cannot load ttreader");
                this.$filePreviewActivity.c4(new C525340KcD((FileContent) FilePreviewFragment.this.c.getValue(), (String) FilePreviewFragment.this.d.getValue()));
            } else {
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                final FilePreviewFragment filePreviewFragment = FilePreviewFragment.this;
                final FilePreviewActivity filePreviewActivity = this.$filePreviewActivity;
                iReaderViewProxy.setListener(new IReaderViewProxy.Listener() { // from class: X.0Ktm
                    @Override // com.bd.im.model.IReaderViewProxy.Listener
                    public final void onInfo(int i2, Bundle bundle) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onInfo what:");
                        sb2.append(i2);
                        sb2.append(" data:");
                        sb2.append(bundle);
                        IMLog.i("FilePreviewFragment", StringBuilderCache.release(sb2));
                        if (i2 == 1000) {
                            filePreviewFragment.vV(FilePreviewFragment.PageStatus.Preview);
                        }
                    }

                    @Override // com.bd.im.model.IReaderViewProxy.Listener
                    public final void onReport(String str, JSONObject jSONObject) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onReport event:");
                        sb2.append(str);
                        sb2.append(" params:");
                        sb2.append(jSONObject);
                        sb2.append(' ');
                        IMLog.i("FilePreviewFragment", StringBuilderCache.release(sb2));
                    }

                    @Override // com.bd.im.model.IReaderViewProxy.Listener
                    public final void onError(int i2, Bundle bundle) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onError what:");
                        sb2.append(i2);
                        sb2.append(" data:");
                        sb2.append(bundle);
                        IMLog.i("FilePreviewFragment", StringBuilderCache.release(sb2));
                        if (i2 == 2002) {
                            Ref.BooleanRef booleanRef2 = booleanRef;
                            if (booleanRef2.element) {
                                booleanRef2.element = false;
                                filePreviewFragment.vV(FilePreviewFragment.PageStatus.NeedPassword);
                                return;
                            } else {
                                FragmentActivity activity = filePreviewFragment.getActivity();
                                if (activity == null) {
                                    return;
                                }
                                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, activity, activity.getString(R.string.__res_0x7f113fcb), null, null, 0, false, null, false, 252, null);
                                return;
                            }
                        }
                        filePreviewActivity.c4(new C525340KcD((FileContent) filePreviewFragment.c.getValue(), (String) filePreviewFragment.d.getValue()));
                    }
                });
                C536210Ktk c536210Ktk = FilePreviewFragment.this.e;
                if (c536210Ktk != null && (recyclerView = c536210Ktk.LIZIZ) != null) {
                    iReaderViewProxy.setHeaderTabView(recyclerView);
                }
                C536210Ktk c536210Ktk2 = FilePreviewFragment.this.e;
                if (c536210Ktk2 != null && (linearLayout = c536210Ktk2.LIZ) != null) {
                    linearLayout.addView(iReaderViewProxy.getRealView(), -1, -1);
                }
                IReaderViewProxy.DefaultImpls.openBook$default(iReaderViewProxy, (String) FilePreviewFragment.this.d.getValue(), null, ((FileContent) FilePreviewFragment.this.c.getValue()).getFormat(), 2, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object uV(kotlin.coroutines.Continuation<? super com.bd.im.model.IReaderViewProxy> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment$getTTReader$1
            if (r0 == 0) goto L7c
            r7 = r9
            com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment$getTTReader$1 r7 = (com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment$getTTReader$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L7c
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r1 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 1
            if (r0 == 0) goto L3e
            if (r0 != r5) goto L82
            java.lang.Object r4 = r7.L$1
            com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService r4 = (com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService) r4
            java.lang.Object r2 = r7.L$0
            androidx.fragment.app.Fragment r2 = (androidx.fragment.app.Fragment) r2
            kotlin.ResultKt.throwOnFailure(r1)
        L2a:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            r1 = 0
            if (r0 == 0) goto L3d
            android.content.Context r0 = r2.getContext()
            if (r0 == 0) goto L3d
            com.bd.im.model.IReaderViewProxy r1 = r4.createReaderView(r0)
        L3d:
            return r1
        L3e:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService$Companion r0 = com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService.Companion
            com.ss.android.ugc.aweme.im.document.api.IDocumentProxyService r4 = r0.get()
            r7.L$0 = r8
            r7.L$1 = r4
            r7.label = r5
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r7)
            r3.<init>(r0, r5)
            r3.initCancellability()
            kotlin.jvm.internal.ALambdaS843S0100000_12 r2 = new kotlin.jvm.internal.ALambdaS843S0100000_12
            r0 = 117(0x75, float:1.64E-43)
            r2.<init>(r3, r0)
            kotlin.jvm.internal.ALambdaS843S0100000_12 r1 = new kotlin.jvm.internal.ALambdaS843S0100000_12
            r0 = 118(0x76, float:1.65E-43)
            r1.<init>(r3, r0)
            r4.ensureDocumentPlugin(r2, r1, r5)
            java.lang.Object r1 = r3.getResult()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r1 != r0) goto L77
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r7)
        L77:
            if (r1 != r6) goto L7a
            return r6
        L7a:
            r2 = r8
            goto L2a
        L7c:
            com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment$getTTReader$1 r7 = new com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment$getTTReader$1
            r7.<init>(r8, r9)
            goto L12
        L82:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment.uV(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FilePreviewActivity filePreviewActivity;
        DuxButton duxButton;
        EditText editText;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uho);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uii);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mtc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fnp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s4u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iyv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_x_res_0x7f0a8b4f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lx__res_0x7f0a50a1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_w_res_0x7f0a8b4e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.e = new C536210Ktk((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, (DuxButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        FragmentActivity activity = getActivity();
        if (!(activity instanceof FilePreviewActivity) || (filePreviewActivity = (FilePreviewActivity) activity) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass1(filePreviewActivity, null), 3, null);
        C536210Ktk c536210Ktk = this.e;
        if (c536210Ktk != null && (imageView = c536210Ktk.LJFF) != null) {
            imageView.setImageResource(C0L1D.LIZJ((FileContent) this.c.getValue()));
        }
        C536210Ktk c536210Ktk2 = this.e;
        if (c536210Ktk2 != null && (editText = c536210Ktk2.LJI) != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.0Ktn
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    DuxButton duxButton2;
                    DuxButton duxButton3;
                    float f;
                    boolean z = false;
                    if (editable != null && editable.length() > 0) {
                        z = true;
                    }
                    C536210Ktk c536210Ktk3 = this.a.e;
                    if (c536210Ktk3 != null && (duxButton3 = c536210Ktk3.LJII) != null) {
                        if (z) {
                            f = 1.0f;
                        } else {
                            f = 0.5f;
                        }
                        duxButton3.setAlpha(f);
                    }
                    C536210Ktk c536210Ktk4 = this.a.e;
                    if (c536210Ktk4 != null && (duxButton2 = c536210Ktk4.LJII) != null) {
                        duxButton2.setEnabled(z);
                    }
                }
            });
        }
        C536210Ktk c536210Ktk3 = this.e;
        if (c536210Ktk3 != null && (duxButton = c536210Ktk3.LJII) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS25S0200000_12(duxButton, this, 14));
        }
    }
}
