package com.ss.android.ugc.gamora.editor.image.ui;

import X.C1395270mIs;
import X.C2256591DDy;
import X.C550930LcO;
import X.C550950LcQ;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS100S0100000_13;
import android.app.Activity;
import android.content.DialogInterface;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS105S0201000_13;
import kotlin.jvm.internal.ALambdaS22S0010000_12;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes6.dex */
public final class MultiImageSelectionDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public final Activity activity;
    public boolean allSelected;
    public String clickDownLoadSource;
    public final boolean isInfini;
    public final boolean isSlides;
    public final C550930LcO multiImageAdapter;
    public Function2<? super List<Integer>, ? super String, Unit> onSaveListener;
    public Function1<? super List<Integer>, Unit> onSelectListener;
    public Function1<? super Integer, Unit> onSingleSelectListener;
    public Function3<? super Integer, ? super Integer, ? super Integer, Unit> recordDismissScrollDistanceListener;
    public boolean viewInitialized;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final Function2<List<Integer>, String, Unit> getOnSaveListener() {
        return this.onSaveListener;
    }

    public final Function1<List<Integer>, Unit> getOnSelectListener() {
        return this.onSelectListener;
    }

    public final Function1<Integer, Unit> getOnSingleSelectListener() {
        return this.onSingleSelectListener;
    }

    public final Function3<Integer, Integer, Integer, Unit> getRecordDismissScrollDistanceListener() {
        return this.recordDismissScrollDistanceListener;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, null, null, false, false, false, false, false, false, 4094);
    }

    private final void initViewsIfNeeded() {
        CharSequence text;
        if (this.viewInitialized) {
            return;
        }
        setContentView(this.activity.getLayoutInflater().inflate(R.layout.__res_0x7f0d0b90, (ViewGroup) null), new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 260.0f, this.activity.getResources().getDisplayMetrics())));
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        final LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.activity, 0, false);
        ((RecyclerView) findViewById(R.id.rm7)).setLayoutManager(linearLayoutManager);
        ((RecyclerView) findViewById(R.id.rm7)).setAdapter(this.multiImageAdapter);
        this.multiImageAdapter.d.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS890S0100000_6(this, 723), 102), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(652), 102));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass3(null), 3, null);
        ((CompoundButton) findViewById(R.id.rm__res_0x7f0a74af)).setButtonDrawable(ContextCompat.getDrawable(this.activity, R.drawable.__res_0x7f080706));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.rm__res_0x7f0a74af), new ACListenerS43S0100000_6(this, 610));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.rm8), new ACListenerS40S0100000_2(this, 4425));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.rm__res_0x7f0a74ae), new ACListenerS43S0100000_6(this, 611));
        this.viewInitialized = true;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new DialogInterface.OnDismissListener() { // from class: X.0LcR
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int iComputeHorizontalScrollOffset = ((RecyclerView) this.a.findViewById(R.id.rm7)).computeHorizontalScrollOffset();
                int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                Function3<Integer, Integer, Integer, Unit> recordDismissScrollDistanceListener = this.a.getRecordDismissScrollDistanceListener();
                if (recordDismissScrollDistanceListener != null) {
                    recordDismissScrollDistanceListener.invoke(Integer.valueOf(iComputeHorizontalScrollOffset), Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
                }
            }
        });
        TextView textView = (TextView) findViewById(R.id.title);
        if (this.isInfini) {
            if (this.isSlides) {
                text = this.activity.getText(R.string.__res_0x7f11136f);
            } else {
                text = this.activity.getText(R.string.__res_0x7f11136d);
            }
        } else {
            text = this.activity.getText(R.string.__res_0x7f1181a5);
        }
        textView.setText(text);
    }

    public final void setOnSaveListener(Function2<? super List<Integer>, ? super String, Unit> function2) {
        this.onSaveListener = function2;
    }

    public final void setOnSelectListener(Function1<? super List<Integer>, Unit> function1) {
        this.onSelectListener = function1;
    }

    public final void setOnSingleSelectListener(Function1<? super Integer, Unit> function1) {
        this.onSingleSelectListener = function1;
    }

    public final void setRecordDismissScrollDistanceListener(Function3<? super Integer, ? super Integer, ? super Integer, Unit> function3) {
        this.recordDismissScrollDistanceListener = function3;
    }

    public final void mobSelectAllClick(boolean z) {
        CreativeMonitorExperiment.LJII("select_all_photo", new ALambdaS22S0010000_12(z, 15));
    }

    @DebugMetadata(c = "com.ss.android.ugc.gamora.editor.image.ui.MultiImageSelectionDialog$initViewsIfNeeded$3", f = "MultiImageSelectionDialog.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.gamora.editor.image.ui.MultiImageSelectionDialog$initViewsIfNeeded$3, reason: invalid class name */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiImageSelectionDialog.this.new AnonymousClass3(continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final MultiImageSelectionDialog multiImageSelectionDialog = MultiImageSelectionDialog.this;
                MutableStateFlow mutableStateFlow = multiImageSelectionDialog.multiImageAdapter.g;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0LQa
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        int iIntValue = ((Number) obj2).intValue();
                        Function1<Integer, Unit> onSingleSelectListener = multiImageSelectionDialog.getOnSingleSelectListener();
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
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void refreshSaveBtnText(int i) {
        if (i > 0) {
            TextView textView = (TextView) findViewById(R.id.rm__res_0x7f0a74ae);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) this.activity.getText(R.string.__res_0x7f11772f));
            sb.append('(');
            sb.append(i);
            sb.append(')');
            textView.setText(StringBuilderCache.release(sb));
            View viewFindViewById = findViewById(R.id.rm__res_0x7f0a74ae);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) this.activity.getText(R.string.__res_0x7f11772f));
            sb2.append('(');
            sb2.append(i);
            sb2.append(")张图片");
            viewFindViewById.setContentDescription(StringBuilderCache.release(sb2));
            return;
        }
        ((TextView) findViewById(R.id.rm__res_0x7f0a74ae)).setText(this.activity.getText(R.string.__res_0x7f11772f));
    }

    public final void updateImg(int i, String imageSrc) {
        Intrinsics.checkNotNullParameter(imageSrc, "imageSrc");
        C550930LcO c550930LcO = this.multiImageAdapter;
        c550930LcO.getClass();
        if (FileUtils.LIZJ(imageSrc)) {
            ArrayList<C550950LcQ> arrayList = c550930LcO.b;
            C550950LcQ c550950LcQ = arrayList.get(i);
            SelectionItemMode itemMode = c550950LcQ.LIZIZ;
            int i2 = c550950LcQ.LIZJ;
            Intrinsics.checkNotNullParameter(itemMode, "itemMode");
            arrayList.set(i, new C550950LcQ(imageSrc, itemMode, i2));
            c550930LcO.notifyItemChanged(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiImageSelectionDialog(Activity activity, boolean z, boolean z2) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.isInfini = z;
        this.isSlides = z2;
        this.multiImageAdapter = new C550930LcO(activity, CollectionsKt__CollectionsKt.emptyList());
    }

    public final void show(int i, List<C550950LcQ> srcList, List<Integer> list, String str) {
        Intrinsics.checkNotNullParameter(srcList, "srcList");
        this.clickDownLoadSource = str;
        initViewsIfNeeded();
        this.allSelected = false;
        C550930LcO c550930LcO = this.multiImageAdapter;
        c550930LcO.getClass();
        ArrayList<C550950LcQ> arrayList = c550930LcO.b;
        arrayList.clear();
        arrayList.addAll(srcList);
        c550930LcO.h.clear();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                c550930LcO.h.add(Integer.valueOf(((Number) it.next()).intValue()));
            }
            Integer num = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) list);
            if (num != null) {
                c550930LcO.f.setValue(Integer.valueOf(num.intValue()));
            }
        }
        c550930LcO.notifyDataSetChanged();
        c550930LcO.c.onNext(Integer.valueOf(c550930LcO.h.size()));
        C1395270mIs.LIZJ(0L, new ALambdaS105S0201000_13(i, (int) this, (MultiImageSelectionDialog) list, (List<Integer>) 1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }
}
