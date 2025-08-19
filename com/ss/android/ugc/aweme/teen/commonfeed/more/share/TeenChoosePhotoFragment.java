package com.ss.android.ugc.aweme.teen.commonfeed.more.share;

import X.C05PM;
import X.C0G0D;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.content.DialogInterface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes23.dex */
public final class TeenChoosePhotoFragment extends SafeBottomDialogFragment {
    public boolean allSelected;
    public Aweme aweme;
    public View closeBtn;
    public View contentView;
    public C05PM multiImageAdapter;
    public Function0<Unit> onDismiss;
    public Function1<? super List<Integer>, Unit> onSaveClickListener;
    public Function1<? super Integer, Unit> onSingleSelectListener;
    public RecyclerView recyclerView;
    public DmtTextView saveBtn;
    public CheckBox selectAll;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/commonfeed/more/share/TeenChoosePhotoFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenChoosePhotoFragment";
    }

    public final Function0<Unit> getOnDismiss() {
        return this.onDismiss;
    }

    public final Function1<List<Integer>, Unit> getOnSaveClickListener() {
        return this.onSaveClickListener;
    }

    public final Function1<Integer, Unit> getOnSingleSelectListener() {
        return this.onSingleSelectListener;
    }

    private final void initView() {
        Aweme aweme;
        FragmentActivity activity = getActivity();
        if (activity == null || (aweme = this.aweme) == null) {
            return;
        }
        View view = this.closeBtn;
        DmtTextView dmtTextView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("closeBtn");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4111));
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(activity, 0, false));
        C05PM c05pm = new C05PM(activity, getImageUrlsFromAweme(aweme));
        this.multiImageAdapter = c05pm;
        PublishSubject publishSubject = c05pm.d;
        if (publishSubject != null) {
            publishSubject.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 383), 99), new AConsumerS90S0100000_2((Function1) AFLambdaS354S0000000_2.get$arr$(172), 99));
        }
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(this.multiImageAdapter);
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass4(null), 3, null);
        CheckBox checkBox = this.selectAll;
        if (checkBox == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAll");
            checkBox = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(checkBox, new ACListenerS40S0100000_2(this, 4112));
        DmtTextView dmtTextView2 = this.saveBtn;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
        } else {
            dmtTextView = dmtTextView2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 4113));
    }

    public final void setOnDismiss(Function0<Unit> function0) {
        this.onDismiss = function0;
    }

    public final void setOnSaveClickListener(Function1<? super List<Integer>, Unit> function1) {
        this.onSaveClickListener = function1;
    }

    public final void setOnSingleSelectListener(Function1<? super Integer, Unit> function1) {
        this.onSingleSelectListener = function1;
    }

    private final List<ImageUrlStruct> getImageUrlsFromAweme(Aweme aweme) {
        return C0G0D.LIZIZ(aweme.images);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Function0<Unit> function0 = this.onDismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.SafeBottomDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View view;
        super.onActivityCreated(bundle);
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.teen.commonfeed.more.share.TeenChoosePhotoFragment$initView$4", f = "TeenChoosePhotoFragment.kt", i = {}, l = {114}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.teen.commonfeed.more.share.TeenChoosePhotoFragment$initView$4, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TeenChoosePhotoFragment.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableStateFlow mutableStateFlow;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final TeenChoosePhotoFragment teenChoosePhotoFragment = TeenChoosePhotoFragment.this;
                C05PM c05pm = teenChoosePhotoFragment.multiImageAdapter;
                if (c05pm != null && (mutableStateFlow = c05pm.g) != null) {
                    FlowCollector flowCollector = new FlowCollector() { // from class: X.08wd
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        public final Object emit(Object obj2, Continuation continuation) {
                            int iIntValue = ((Number) obj2).intValue();
                            Function1<Integer, Unit> onSingleSelectListener = teenChoosePhotoFragment.getOnSingleSelectListener();
                            if (onSingleSelectListener != null) {
                                onSingleSelectListener.invoke(Boxing.boxInt(iIntValue));
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void refreshSaveBtnText(int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(UnitUtils.dp2px(8.0d));
        DmtTextView dmtTextView = null;
        if (i > 0) {
            DmtTextView dmtTextView2 = this.saveBtn;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                dmtTextView2 = null;
            }
            dmtTextView2.setEnabled(true);
            DmtTextView dmtTextView3 = this.saveBtn;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                dmtTextView3 = null;
            }
            dmtTextView3.setText(getString(R.string.__res_0x7f118865, Integer.valueOf(i)));
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060156));
        } else {
            DmtTextView dmtTextView4 = this.saveBtn;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                dmtTextView4 = null;
            }
            dmtTextView4.setEnabled(false);
            DmtTextView dmtTextView5 = this.saveBtn;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
                dmtTextView5 = null;
            }
            dmtTextView5.setText(R.string.__res_0x7f118864);
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060035));
        }
        DmtTextView dmtTextView6 = this.saveBtn;
        if (dmtTextView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
        } else {
            dmtTextView = dmtTextView6;
        }
        dmtTextView.setBackgroundDrawable(gradientDrawable);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dj7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.closeBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dj9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.saveBtn = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dj6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.selectAll = (CheckBox) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dj__res_0x7f0a1b6f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        initView();
        Aweme aweme = this.aweme;
        if (aweme != null) {
            int i = 0;
            int i2 = aweme.photosCurPos;
            if (i2 >= 0) {
                i = i2;
            }
            C05PM c05pm = this.multiImageAdapter;
            if (c05pm != null) {
                List<ImageUrlStruct> imageUrls = getImageUrlsFromAweme(aweme);
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i));
                Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
                ArrayList<ImageUrlStruct> arrayList = c05pm.b;
                arrayList.clear();
                arrayList.addAll(imageUrls);
                ((ArrayList) c05pm.h).clear();
                if (listListOf != null) {
                    Iterator it = listListOf.iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        ((ArrayList) c05pm.h).add(Integer.valueOf(iIntValue));
                    }
                    Integer num = (Integer) CollectionsKt___CollectionsKt.lastOrNull(listListOf);
                    if (num != null) {
                        c05pm.f.setValue(Integer.valueOf(num.intValue()));
                    }
                }
                c05pm.c.onNext(Integer.valueOf(((ArrayList) c05pm.h).size()));
            }
            RecyclerView recyclerView = this.recyclerView;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
                recyclerView = null;
            }
            recyclerView.scrollToPosition(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3633, viewGroup, false);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void show(Aweme aweme, FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.aweme = aweme;
        super.show(manager, str);
    }
}
