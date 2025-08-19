package com.ss.android.ugc.aweme.goldbooster.popup.activity;

import X.C0WJ2;
import X.C1145080fnL;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.goldbooster_api.popup.BaseWidget;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonWidget;
import com.ss.android.ugc.aweme.goldbooster_api.popup.Icon;
import com.ss.android.ugc.aweme.goldbooster_api.popup.ImageWidget;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupCloseButton;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupContainer;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupHeadImage;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupStruct;
import com.ss.android.ugc.aweme.goldbooster_api.popup.PopupUIStruct;
import com.ss.android.ugc.aweme.goldbooster_api.popup.TextWidget;
import com.ss.android.ugc.aweme.goldbooster_api.popup.WidgetWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS81S0100100_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PopupV2Processor {
    public final Activity LIZ;
    public final PopupStruct LIZIZ;
    public final CustomPopup LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final boolean LJFF;
    public final IGoldBoosterDialog LJI;
    public final C0WJ2 LJII;

    public final void LIZ() {
        String url;
        String url2;
        String url3;
        String url4;
        String url5;
        String url6;
        String url7;
        String url8;
        String url9;
        String url10;
        C1145080fnL c1145080fnL = new C1145080fnL(this.LIZIZ, new ALambdaS81S0100100_25(this, System.currentTimeMillis(), 0), new ALambdaS856S0100000_25(this, 194));
        PopupUIStruct uiInfo = c1145080fnL.LIZ.getUiInfo();
        if (uiInfo != null) {
            PopupContainer container = uiInfo.getContainer();
            if (container != null) {
                url = container.getUrl();
            } else {
                url = null;
            }
            if (C1145080fnL.LIZIZ(url)) {
                ArrayList<String> arrayList = c1145080fnL.LIZLLL;
                PopupContainer container2 = uiInfo.getContainer();
                if (container2 != null) {
                    url10 = container2.getUrl();
                } else {
                    url10 = null;
                }
                Intrinsics.checkNotNull(url10);
                arrayList.add(url10);
            }
            PopupHeadImage headImage = uiInfo.getHeadImage();
            if (headImage != null) {
                url2 = headImage.getUrl();
            } else {
                url2 = null;
            }
            if (C1145080fnL.LIZIZ(url2)) {
                ArrayList<String> arrayList2 = c1145080fnL.LIZLLL;
                PopupHeadImage headImage2 = uiInfo.getHeadImage();
                if (headImage2 != null) {
                    url9 = headImage2.getUrl();
                } else {
                    url9 = null;
                }
                Intrinsics.checkNotNull(url9);
                arrayList2.add(url9);
            }
            PopupCloseButton closeButton = uiInfo.getCloseButton();
            if (closeButton != null) {
                url3 = closeButton.getUrl();
            } else {
                url3 = null;
            }
            if (C1145080fnL.LIZIZ(url3)) {
                ArrayList<String> arrayList3 = c1145080fnL.LIZLLL;
                PopupCloseButton closeButton2 = uiInfo.getCloseButton();
                if (closeButton2 != null) {
                    url8 = closeButton2.getUrl();
                } else {
                    url8 = null;
                }
                Intrinsics.checkNotNull(url8);
                arrayList3.add(url8);
            }
            List<WidgetWrapper> widgets = uiInfo.getWidgets();
            if (widgets != null) {
                for (WidgetWrapper widgetWrapper : widgets) {
                    BaseWidget widget = widgetWrapper.getWidget();
                    if (widget instanceof TextWidget) {
                        BaseWidget widget2 = widgetWrapper.getWidget();
                        Intrinsics.checkNotNull(widget2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.TextWidget");
                        Icon icon = ((TextWidget) widget2).getIcon();
                        if (icon != null) {
                            url4 = icon.getUrl();
                        } else {
                            url4 = null;
                        }
                        if (C1145080fnL.LIZIZ(url4)) {
                            ArrayList<String> arrayList4 = c1145080fnL.LIZLLL;
                            BaseWidget widget3 = widgetWrapper.getWidget();
                            Intrinsics.checkNotNull(widget3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.TextWidget");
                            Icon icon2 = ((TextWidget) widget3).getIcon();
                            if (icon2 != null) {
                                url5 = icon2.getUrl();
                            } else {
                                url5 = null;
                            }
                            Intrinsics.checkNotNull(url5);
                            arrayList4.add(url5);
                        }
                    } else if (widget instanceof ImageWidget) {
                        BaseWidget widget4 = widgetWrapper.getWidget();
                        Intrinsics.checkNotNull(widget4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.ImageWidget");
                        if (C1145080fnL.LIZIZ(((ImageWidget) widget4).getImageUrl())) {
                            ArrayList<String> arrayList5 = c1145080fnL.LIZLLL;
                            BaseWidget widget5 = widgetWrapper.getWidget();
                            Intrinsics.checkNotNull(widget5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.ImageWidget");
                            String imageUrl = ((ImageWidget) widget5).getImageUrl();
                            Intrinsics.checkNotNull(imageUrl);
                            arrayList5.add(imageUrl);
                        }
                    } else if (widget instanceof ButtonWidget) {
                        BaseWidget widget6 = widgetWrapper.getWidget();
                        Intrinsics.checkNotNull(widget6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonWidget");
                        Icon icon3 = ((ButtonWidget) widget6).getIcon();
                        if (icon3 != null) {
                            url6 = icon3.getUrl();
                        } else {
                            url6 = null;
                        }
                        if (C1145080fnL.LIZIZ(url6)) {
                            ArrayList<String> arrayList6 = c1145080fnL.LIZLLL;
                            BaseWidget widget7 = widgetWrapper.getWidget();
                            Intrinsics.checkNotNull(widget7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.goldbooster_api.popup.ButtonWidget");
                            Icon icon4 = ((ButtonWidget) widget7).getIcon();
                            if (icon4 != null) {
                                url7 = icon4.getUrl();
                            } else {
                                url7 = null;
                            }
                            Intrinsics.checkNotNull(url7);
                            arrayList6.add(url7);
                        }
                    }
                }
            }
            c1145080fnL.LIZ(0);
        }
    }

    public /* synthetic */ PopupV2Processor(FragmentActivity fragmentActivity, PopupStruct popupStruct, CustomPopup customPopup, Function0 function0, Function0 function02) {
        this(fragmentActivity, popupStruct, customPopup, function0, function02, true);
    }

    public PopupV2Processor(Activity activity, PopupStruct popup, CustomPopup dialog, Function0<Unit> onShow, Function0<Unit> onDismiss, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(onShow, "onShow");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        this.LIZ = activity;
        this.LIZIZ = popup;
        this.LIZJ = dialog;
        this.LIZLLL = onShow;
        this.LJ = onDismiss;
        this.LJFF = z;
        this.LJI = GoldBoosterDialogDowngradeImpl.LIZ();
        PopType popType = PopType.POP_TYPE_DYNAMIC;
        String key = popup.getKey();
        this.LJII = new C0WJ2(popType, key == null ? "" : key, -1);
    }
}
