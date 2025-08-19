package com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner;

import X.InterfaceC833600WgF;
import android.app.Activity;
import android.app.Dialog;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class PrivacyDialogBusinessInnerJingXuanService implements IPrivacyDialogBusinessInnerService {
    @Override // com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.IPrivacyDialogBusinessInnerService
    public boolean enableThreeButton() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.inner.IPrivacyDialogBusinessInnerService
    public boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "enable_privacy_dialog_new_jingxuan", ClientExpManager.enable_privacy_dialog_new_jingxuan());
    }

    public Dialog showPrivacyDialogForDouyinOS(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForDylite(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForHubble(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForHuoShan(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForJingXuan(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PrivacyDialogManager.LIZ.LJIJJLI(context);
    }

    public Dialog showPrivacyDialogForLegou(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForMaya(Activity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForDouyinOS(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForDylite(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForHubble(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForHuoShan(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForLegou(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForMaya(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public Dialog showPrivacyDialogForJingXuan(Activity context, InterfaceC833600WgF interfaceC833600WgF) {
        Intrinsics.checkNotNullParameter(context, "context");
        return PrivacyDialogManager.LIZ.LJIL(context, interfaceC833600WgF);
    }
}
