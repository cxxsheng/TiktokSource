package com.bytedance.livesdk.preview.merge;

import X.AbstractC925760a5b;
import X.C06LN;
import X.C922050Zzc;
import X.InterfaceC1616790s4A;
import X.InterfaceC1625206Hv;
import X.InterfaceC924900a4D;
import Y.AConsumerS109S0100000_22;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.livesdk.preview.base.PreviewWidgetState;
import com.bytedance.livesdk.preview.event.VHDispatcher;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class AbsMergeWidget extends AbstractC925760a5b implements InterfaceC1625206Hv<LayerContext> {
    public LayerContext componentContext;
    public ElementType elementType;
    public CompositeDisposable mergeCompositeDisposable;
    public MergeDataContext mergeContext;
    public C06LN mergeWidgetManager;
    public C922050Zzc unRecyclableData;
    public PreviewWidgetState mergeStatus = PreviewWidgetState.UNLOAD;
    public MergeWidgetEnvironment loadedEnvironment = MergeWidgetEnvironment.NULL;
    public Function1<? super VHEvent, Unit> eventConsumer = new ALambdaS906S0100000_22(this, 271);

    public InterfaceC924900a4D getSubService() {
        return null;
    }

    public abstract void handleLifeEvent(VHEvent vHEvent);

    public abstract boolean isPreviewWidget();

    @Override // X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public void otherWidgetVisibilityChange(boolean z, String callWidgetTag, String changeWidgetTag) {
        Intrinsics.checkNotNullParameter(callWidgetTag, "callWidgetTag");
        Intrinsics.checkNotNullParameter(changeWidgetTag, "changeWidgetTag");
    }

    public boolean subscribeDirect() {
        return false;
    }

    @Override // X.InterfaceC1625206Hv
    public LayerContext getComponentContext() {
        return this.componentContext;
    }

    @Override // X.InterfaceC1625206Hv
    public ElementType getElementType() {
        return this.elementType;
    }

    public final MergeWidgetEnvironment getLoadedEnvironment() {
        return this.loadedEnvironment;
    }

    public final PreviewWidgetState getMergeStatus() {
        return this.mergeStatus;
    }

    public final C06LN getMergeWidgetManager() {
        return this.mergeWidgetManager;
    }

    public final C922050Zzc getUnRecyclableData() {
        return this.unRecyclableData;
    }

    @Override // X.AbstractC925760a5b, X.InterfaceC1429805bx
    public Lifecycle getLifecycleCompat() {
        LifecycleRegistry lifecycleRegistry = this.lifecycleRegistry;
        Intrinsics.checkNotNullExpressionValue(lifecycleRegistry, "lifecycleRegistry");
        return lifecycleRegistry;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MergeWidgetEnvironment {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MergeWidgetEnvironment[] $VALUES;
        public static final MergeWidgetEnvironment LIVE;
        public static final MergeWidgetEnvironment NULL;
        public static final MergeWidgetEnvironment PREVIEW;

        public static EnumEntries<MergeWidgetEnvironment> getEntries() {
            return $ENTRIES;
        }

        public static MergeWidgetEnvironment[] values() {
            return (MergeWidgetEnvironment[]) $VALUES.clone();
        }

        static {
            MergeWidgetEnvironment mergeWidgetEnvironment = new MergeWidgetEnvironment("NULL", 0);
            NULL = mergeWidgetEnvironment;
            MergeWidgetEnvironment mergeWidgetEnvironment2 = new MergeWidgetEnvironment("PREVIEW", 1);
            PREVIEW = mergeWidgetEnvironment2;
            MergeWidgetEnvironment mergeWidgetEnvironment3 = new MergeWidgetEnvironment("LIVE", 2);
            LIVE = mergeWidgetEnvironment3;
            MergeWidgetEnvironment[] mergeWidgetEnvironmentArr = {mergeWidgetEnvironment, mergeWidgetEnvironment2, mergeWidgetEnvironment3};
            $VALUES = mergeWidgetEnvironmentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mergeWidgetEnvironmentArr);
        }

        public static MergeWidgetEnvironment valueOf(String str) {
            return (MergeWidgetEnvironment) Enum.valueOf(MergeWidgetEnvironment.class, str);
        }

        public MergeWidgetEnvironment(String str, int i) {
        }
    }

    public final MergeDataContext getMergeContext() {
        MergeDataContext mergeDataContext = this.mergeContext;
        if (mergeDataContext != null) {
            return mergeDataContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mergeContext");
        return null;
    }

    public String getMergeTag() {
        String simpleName = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final boolean isRunOnLivePreview() {
        if (this.loadedEnvironment == MergeWidgetEnvironment.PREVIEW) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        if (this.loadedEnvironment != MergeWidgetEnvironment.PREVIEW) {
            this.mergeWidgetManager = null;
        }
    }

    public void onMergeUnLoad() {
        CompositeDisposable compositeDisposable = this.mergeCompositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        if (this.loadedEnvironment == MergeWidgetEnvironment.PREVIEW) {
            this.mergeWidgetManager = null;
        }
    }

    public void onMergeLoad() {
        CompositeDisposable compositeDisposable = this.mergeCompositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.mergeCompositeDisposable = new CompositeDisposable();
        if (isPreviewWidget()) {
            if (subscribeDirect()) {
                final VHDispatcher vHDispatcher = (VHDispatcher) getMergeContext().g.getValue();
                final Function1<? super VHEvent, Unit> consumer = this.eventConsumer;
                vHDispatcher.getClass();
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                ((List) vHDispatcher.LIZ.getValue()).add(consumer);
                autoDispose(new Disposable() { // from class: X.0ZxM
                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                        ((List) vHDispatcher.LIZ.getValue()).remove(consumer);
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return !((List) vHDispatcher.LIZ.getValue()).contains(consumer);
                    }
                });
            } else {
                Disposable disposableSubscribe = getMergeContext().getVhEvent().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 272), 120), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 273), 120));
                if (disposableSubscribe != null) {
                    autoDispose(disposableSubscribe);
                }
            }
        } else {
            Disposable disposableSubscribe2 = getMergeContext().el1().onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 274), 120), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 275), 120));
            if (disposableSubscribe2 != null) {
                autoDispose(disposableSubscribe2);
            }
        }
        MergeDataContext mergeContext = getMergeContext();
        Disposable disposableSubscribe3 = ((InterfaceC1616790s4A) mergeContext.i.LIZ(mergeContext, MergeDataContext.y[3])).onEvent().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 276), 120));
        if (disposableSubscribe3 != null) {
            autoDispose(disposableSubscribe3);
        }
    }

    @Override // X.InterfaceC1625206Hv
    public void setComponentContext(LayerContext layerContext) {
        this.componentContext = layerContext;
    }

    @Override // X.InterfaceC1625206Hv
    public void setElementType(ElementType elementType) {
        this.elementType = elementType;
    }

    public final void setMergeWidgetManager(C06LN c06ln) {
        this.mergeWidgetManager = c06ln;
    }

    public final void setUnRecyclableData(C922050Zzc c922050Zzc) {
        this.unRecyclableData = c922050Zzc;
    }

    public final void setLoadedEnvironment(MergeWidgetEnvironment mergeWidgetEnvironment) {
        Intrinsics.checkNotNullParameter(mergeWidgetEnvironment, "<set-?>");
        this.loadedEnvironment = mergeWidgetEnvironment;
    }

    public final void setMergeContext(MergeDataContext mergeDataContext) {
        Intrinsics.checkNotNullParameter(mergeDataContext, "<set-?>");
        this.mergeContext = mergeDataContext;
    }

    public final void setMergeStatus(PreviewWidgetState previewWidgetState) {
        Intrinsics.checkNotNullParameter(previewWidgetState, "<set-?>");
        this.mergeStatus = previewWidgetState;
    }

    @Deprecated(message = "该方法只会在widget销毁时(activity销毁)执行dispose，请自行处理dispose逻辑")
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        CompositeDisposable compositeDisposable = this.mergeCompositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposable);
        }
    }

    public final void handleSubscribeEvent(Function0<Unit> function0) {
        if (this.mergeStatus == PreviewWidgetState.UNLOAD) {
            return;
        }
        function0.invoke();
    }

    public final void postMergeError(final Throwable th) {
        if (LiveInfraSettingKeys.LIVE_PREVIEW_THROW_EXCEPTION.getValue().booleanValue()) {
            GlobalHandler.LJFF(new Runnable() { // from class: X.0a5f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    throw th;
                }
            });
        }
    }

    public final <R> R runOnLiveInner(Function0<? extends R> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (this.loadedEnvironment == MergeWidgetEnvironment.LIVE) {
            return consumer.invoke();
        }
        return null;
    }

    public final <R> R runOnLivePreview(Function1<? super MergeDataContext, ? extends R> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        if (isRunOnLivePreview() && this.mergeContext != null) {
            return consumer.invoke(getMergeContext());
        }
        return null;
    }

    public final void breakUpEvent(final Function0<Unit> function0) {
        if (LiveInfraSettingKeys.LIVE_PREVIEW_PLAYER_POST_OPT.getValue().booleanValue()) {
            if (this.mergeStatus == PreviewWidgetState.UNLOAD) {
                return;
            }
            function0.invoke();
            return;
        }
        GlobalHandler.LIZIZ().postAtTime(new Runnable() { // from class: X.0a5c
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getMergeStatus() == PreviewWidgetState.UNLOAD) {
                    return;
                }
                function0.invoke();
            }
        }, 5L);
    }

    public final void mergeEnterRoomWithAction(String businesskey, Bundle businessBundle, String clickMethod, Bundle bundle, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(businesskey, "businesskey");
        Intrinsics.checkNotNullParameter(businessBundle, "businessBundle");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        Function5<String, Bundle, String, Bundle, Map<String, String>, Unit> mergeEnterAction = getMergeContext().getMergeEnterAction();
        if (mergeEnterAction != null) {
            mergeEnterAction.invoke(businesskey, businessBundle, clickMethod, bundle, map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void mergeEnterRoomWithAction$default(AbsMergeWidget absMergeWidget, String str, Bundle bundle, String str2, Bundle bundle2, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 8) != 0) {
                bundle2 = null;
            }
            if ((i & 16) != 0) {
                map = new HashMap();
            }
            absMergeWidget.mergeEnterRoomWithAction(str, bundle, str2, bundle2, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mergeEnterRoomWithAction");
    }
}
