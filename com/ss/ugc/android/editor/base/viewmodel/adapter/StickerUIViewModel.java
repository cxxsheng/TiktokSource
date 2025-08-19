package com.ss.ugc.android.editor.base.viewmodel.adapter;

import X.C0SL6;
import X.C0SLA;
import X.C0SNT;
import X.C0SNV;
import X.C0SO1;
import X.C0SO2;
import X.C722920SHf;
import X.C723770SKm;
import X.C724670SNy;
import X.C826260WMr;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StickerUIViewModel extends BaseEditorViewModel {
    public static final C0SL6 Companion = new C0SL6();
    public final MutableLiveData<C0SNT> animSelectedFrame;
    public final MutableLiveData<C0SLA> cancelStickerPlaceholderEvent;
    public final C826260WMr<C0SNT> cancelTextTemplate;
    public final MutableLiveData<Boolean> closeTextPanelEvent;
    public final C826260WMr<Object> infoStickerOperation;
    public final MutableLiveData<C723770SKm> selectStickerEvent;
    public final C826260WMr<C0SO1> showStickerAnimPanelEvent;
    public final C826260WMr<C0SNV> showTextPanelEvent;
    public final C826260WMr<Object> textOperation;
    public final Lazy textPanelTab$delegate;
    public final Lazy textTemplatePanelTab$delegate;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final MutableLiveData<C0SNT> getAnimSelectedFrame() {
        return this.animSelectedFrame;
    }

    public final MutableLiveData<C0SLA> getCancelStickerPlaceholderEvent() {
        return this.cancelStickerPlaceholderEvent;
    }

    public final C826260WMr<C0SNT> getCancelTextTemplate() {
        return this.cancelTextTemplate;
    }

    public final MutableLiveData<Boolean> getCloseTextPanelEvent() {
        return this.closeTextPanelEvent;
    }

    public final C826260WMr<Object> getInfoStickerOperation() {
        return this.infoStickerOperation;
    }

    public final MutableLiveData<C723770SKm> getSelectStickerEvent() {
        return this.selectStickerEvent;
    }

    public final C826260WMr<C0SO1> getShowStickerAnimPanelEvent() {
        return this.showStickerAnimPanelEvent;
    }

    public final C826260WMr<C0SNV> getShowTextPanelEvent() {
        return this.showTextPanelEvent;
    }

    public final C826260WMr<Object> getTextOperation() {
        return this.textOperation;
    }

    public final MutableLiveData<C724670SNy> getTextPanelTab() {
        return (MutableLiveData) this.textPanelTab$delegate.getValue();
    }

    public final C826260WMr<C0SO2> getTextTemplatePanelTab() {
        return (C826260WMr) this.textTemplatePanelTab$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StickerUIViewModel(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.showTextPanelEvent = new C826260WMr<>();
        this.textPanelTab$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(438));
        this.cancelStickerPlaceholderEvent = new MutableLiveData<>();
        this.animSelectedFrame = new MutableLiveData<>();
        this.showStickerAnimPanelEvent = new C826260WMr<>();
        this.selectStickerEvent = C722920SHf.LIZIZ(getNleEditorContext(), "select_sticker_event");
        this.textOperation = new C826260WMr<>();
        this.infoStickerOperation = new C826260WMr<>();
        this.closeTextPanelEvent = C722920SHf.LIZIZ(getNleEditorContext(), "close_cover_text_panel_event");
        this.textTemplatePanelTab$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(439));
        this.cancelTextTemplate = new C826260WMr<>();
    }
}
