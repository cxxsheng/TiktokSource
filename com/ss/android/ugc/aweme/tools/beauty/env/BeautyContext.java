package com.ss.android.ugc.aweme.tools.beauty.env;

import X.C1370140leL;
import X.InterfaceC1366660lYj;
import X.InterfaceC1370620lf7;
import X.InterfaceC1392390mEE;
import X.InterfaceC1394080mGx;
import X.InterfaceC1394120mH1;
import X.InterfaceC1394130mH2;
import X.InterfaceC1394140mH3;
import X.InterfaceC1394150mH4;
import X.InterfaceC1394270mHG;
import X.InterfaceC290650BKq;
import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BeautyContext extends C1370140leL {
    public static int beautificationMode;
    public static InterfaceC1370620lf7 beautyDataMonitor;
    public static Function2<? super Context, ? super String, Unit> beautyDmtToast;
    public static InterfaceC290650BKq beautyResetDialog;
    public static InterfaceC1366660lYj beautyToast;
    public static Context context;
    public static boolean enableQuickShootExperiment;
    public static int iconShape;
    public static InterfaceC1394130mH2 infoStickerRepository;
    public static boolean isBeautyClearGenderRecognize;
    public static boolean isMBeautyMode;
    public static boolean isOpenOptimizeRecordEdit;
    public static InterfaceC1392390mEE storeFullDialog;
    public static InterfaceC1394140mH3 ulikeAVAB;
    public static InterfaceC1394080mGx ulikeAVSetting;
    public static WeakReference<InterfaceC1394120mH1> ulikeBeautyViewAction;
    public static InterfaceC1394150mH4 ulikeDataSp;
    public static boolean ulikeSupportSeekClear;
    public static InterfaceC1394270mHG useBeautyComposer;
    public static boolean useBeautyUiRefactor;
    public static boolean useMInstantBeauty;
    public static final BeautyContext INSTANCE = new BeautyContext();
    public static boolean useComposerPanel = true;
    public static boolean supportSeekClear = true;

    @Deprecated(message = "do not use this class any more since version 1340")
    public static /* synthetic */ void getIconShape$annotations() {
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public static /* synthetic */ void getInfoStickerRepository$annotations() {
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public static /* synthetic */ void getUlikeAVAB$annotations() {
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public static /* synthetic */ void getUlikeBeautyViewAction$annotations() {
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public static /* synthetic */ void getUlikeDataSp$annotations() {
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public static /* synthetic */ void getUlikeSupportSeekClear$annotations() {
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public static /* synthetic */ void getUseComposerPanel$annotations() {
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final InterfaceC1394130mH2 getInfoStickerRepository() {
        return null;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final InterfaceC1394140mH3 getUlikeAVAB() {
        return null;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final InterfaceC1394150mH4 getUlikeDataSp() {
        return null;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final void setInfoStickerRepository(InterfaceC1394130mH2 repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final void setUlikeAVAB(InterfaceC1394140mH3 ulikeAVAB2) {
        Intrinsics.checkNotNullParameter(ulikeAVAB2, "ulikeAVAB");
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final void setUlikeDataSp(InterfaceC1394150mH4 sp) {
        Intrinsics.checkNotNullParameter(sp, "sp");
    }

    public final boolean enableQuickShootExperiment() {
        return enableQuickShootExperiment;
    }

    public final int getBeautificationMode() {
        return beautificationMode;
    }

    public final InterfaceC1370620lf7 getBeautyDataMonitor() {
        return beautyDataMonitor;
    }

    public final InterfaceC290650BKq getBeautyDialog() {
        return beautyResetDialog;
    }

    public final Function2<Context, String, Unit> getBeautyDmtToast() {
        return beautyDmtToast;
    }

    public final InterfaceC1366660lYj getBeautyToast() {
        return beautyToast;
    }

    public final Context getContext() {
        return context;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final int getIconShape() {
        return iconShape;
    }

    public final InterfaceC1392390mEE getStoreFullDialog() {
        return storeFullDialog;
    }

    public final InterfaceC1394080mGx getUlikeAVSetting() {
        return ulikeAVSetting;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final boolean getUlikeSupportSeekClear() {
        return ulikeSupportSeekClear;
    }

    public final boolean getUseBeautyUiRefactor() {
        return useBeautyUiRefactor;
    }

    public final boolean isClearBeautyGenderRecognize() {
        return isBeautyClearGenderRecognize;
    }

    public final boolean isMBeautyMode() {
        return isMBeautyMode;
    }

    public final boolean isOpenOptimizeRecordEdit() {
        return isOpenOptimizeRecordEdit;
    }

    public final boolean supportSeekClear() {
        return supportSeekClear;
    }

    public final InterfaceC1394270mHG useComposer() {
        return useBeautyComposer;
    }

    @Deprecated(message = "use useComposer")
    public final boolean useComposerBeautyPanel() {
        return useComposerPanel;
    }

    public final boolean useMInstantBeauty() {
        return useMInstantBeauty;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final InterfaceC1394120mH1 getUlikeBeautyViewAction() {
        WeakReference<InterfaceC1394120mH1> weakReference = ulikeBeautyViewAction;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void setBeautificationMode(int i) {
        beautificationMode = i;
    }

    public final void setClearBeautyGenderRecognize(boolean z) {
        isBeautyClearGenderRecognize = z;
    }

    public final void setContext(Context context2) {
        context = context2;
    }

    public final void setDmtToastImpl(Function2<? super Context, ? super String, Unit> function2) {
        beautyDmtToast = function2;
    }

    public final void setEnableQuickShootExperiment(boolean z) {
        enableQuickShootExperiment = z;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final void setIconShape(int i) {
        iconShape = i;
    }

    public final void setIsMBeautyMode(boolean z) {
        isMBeautyMode = z;
    }

    public final void setOpenOptimizeRecordEdit(boolean z) {
        isOpenOptimizeRecordEdit = z;
    }

    public final void setSupportSeekClear(boolean z) {
        supportSeekClear = z;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final void setUlikeSupportSeekClear(boolean z) {
        ulikeSupportSeekClear = z;
    }

    public final void setUseBeautyUiRefactor(boolean z) {
        useBeautyUiRefactor = z;
    }

    @Deprecated(message = "use setUseComposer")
    public final void setUseComposerBeautyPanel(boolean z) {
        useComposerPanel = z;
    }

    public final void setUseMInstantBeauty(boolean z) {
        useMInstantBeauty = z;
    }

    public final void setBeautyDataMonitor(InterfaceC1370620lf7 dataMonitor) {
        Intrinsics.checkNotNullParameter(dataMonitor, "dataMonitor");
        beautyDataMonitor = dataMonitor;
    }

    public final void setBeautyDialog(InterfaceC290650BKq resetDialog) {
        Intrinsics.checkNotNullParameter(resetDialog, "resetDialog");
        beautyResetDialog = resetDialog;
    }

    public final void setStoreFullDialog(InterfaceC1392390mEE dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        storeFullDialog = dialog;
    }

    public final void setToastImpl(InterfaceC1366660lYj toast) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        beautyToast = toast;
    }

    public final void setUlikeAVSetting(InterfaceC1394080mGx ulikeAVSetting2) {
        Intrinsics.checkNotNullParameter(ulikeAVSetting2, "ulikeAVSetting");
        ulikeAVSetting = ulikeAVSetting2;
    }

    public final void setUseComposer(InterfaceC1394270mHG useComposer) {
        Intrinsics.checkNotNullParameter(useComposer, "useComposer");
        useBeautyComposer = useComposer;
    }

    @Deprecated(message = "do not use this class any more since version 1340")
    public final void setUlikeBeautyViewAction(InterfaceC1394120mH1 interfaceC1394120mH1) {
        if (interfaceC1394120mH1 != null) {
            ulikeBeautyViewAction = new WeakReference<>(interfaceC1394120mH1);
        }
    }
}
