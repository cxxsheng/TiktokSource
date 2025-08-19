package com.ss.android.ugc.aweme.sharer.panelv2.base;

import X.C0CZB;
import X.InterfaceC1081140e8D;
import X.InterfaceC1082590eAY;
import X.InterfaceC1085420eF7;
import X.InterfaceC1087020eHh;
import X.InterfaceC1087090eHo;
import X.InterfaceC1087100eHp;
import X.InterfaceC1094210eTI;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class DefaultChannel {
    public final InterfaceC1087020eHh callBack;
    public C0CZB channelDesc;
    public boolean isChannel;
    public InterfaceC1081140e8D key;
    public final InterfaceC1085420eF7 model;
    public final SharePackage sharePackage;
    public Bundle sortParams;

    public boolean badge() {
        return false;
    }

    public boolean canLight() {
        return false;
    }

    public boolean canShow() {
        return false;
    }

    public boolean dismissForDisableAction() {
        return false;
    }

    public boolean execute() {
        return true;
    }

    public SheetAction getOldAction() {
        return null;
    }

    public InterfaceC1094210eTI getOldChannel() {
        return null;
    }

    public void initChannel() {
    }

    public boolean isInstalled() {
        return true;
    }

    public String key() {
        return "";
    }

    public String label() {
        return "";
    }

    public String notInstalledTip() {
        return "";
    }

    public void onChannelShow() {
    }

    public void setAnimView(ImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void setShareDesc(C0CZB channelDesc) {
        Intrinsics.checkNotNullParameter(channelDesc, "channelDesc");
    }

    public void unSupportScene(InterfaceC1082590eAY type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public final InterfaceC1087020eHh getCallBack() {
        return this.callBack;
    }

    public final C0CZB getChannelDesc() {
        return this.channelDesc;
    }

    public InterfaceC1081140e8D getKey() {
        return this.key;
    }

    public final InterfaceC1085420eF7 getModel() {
        return this.model;
    }

    public final SharePackage getSharePackage() {
        return this.sharePackage;
    }

    public final boolean isChannel() {
        return this.isChannel;
    }

    public Bundle genSortParams() {
        return new Bundle();
    }

    public InterfaceC1087090eHo iconModel() {
        return new InterfaceC1087090eHo() { // from class: X.0eHm
            @Override // X.InterfaceC1087090eHo
            public final int getIconId() {
                return 0;
            }
        };
    }

    public InterfaceC1087100eHp labelModel() {
        return new InterfaceC1087100eHp() { // from class: X.0eHl
            @Override // X.InterfaceC1087100eHp
            public final String LIZ() {
                return "";
            }
        };
    }

    public final Bundle getSortMethod() {
        Bundle bundle = this.sortParams;
        if (bundle != null) {
            return bundle;
        }
        Bundle bundleGenSortParams = genSortParams();
        this.sortParams = bundleGenSortParams;
        return bundleGenSortParams;
    }

    public final void setChannel(boolean z) {
        this.isChannel = z;
    }

    public final void setChannelDesc(C0CZB c0czb) {
        this.channelDesc = c0czb;
    }

    public void setKey(InterfaceC1081140e8D interfaceC1081140e8D) {
        Intrinsics.checkNotNullParameter(interfaceC1081140e8D, "<set-?>");
        this.key = interfaceC1081140e8D;
    }

    public void setChannelDrawable(ImageView iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        iconView.setImageResource(iconModel().getIconId());
    }

    public void setChannelTitle(TextView labelView) {
        Intrinsics.checkNotNullParameter(labelView, "labelView");
        labelView.setText(labelModel().LIZ());
    }

    public DefaultChannel(SharePackage sharePackage, InterfaceC1085420eF7 model, InterfaceC1087020eHh callBack) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.sharePackage = sharePackage;
        this.model = model;
        this.callBack = callBack;
        this.key = DefaultChannelKey.f67default;
    }

    public void setIconAndTitle(ImageView iconView, TextView labelView, VisualMode mode) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        Intrinsics.checkNotNullParameter(labelView, "labelView");
        Intrinsics.checkNotNullParameter(mode, "mode");
        setChannelDrawable(iconView);
        setChannelTitle(labelView);
    }
}
