package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C1382410ly8;
import X.C1382510lyI;
import X.C693630R2o;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.jedi.arch.JediFloatEvent;
import com.bytedance.jedi.arch.JediIntEvent;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.jedi.arch.JediUnitEvent;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class DraftTransState implements State {
    public final JediUnitEvent allDraftMigrated;
    public final JediUnitEvent connectSuccess;
    public final JediUnitEvent dataSourceError;
    public final JediBooleanEvent finish;
    public final JediUnitEvent genQrCodeError;
    public final JediUnitEvent genSecretKeyError;
    public final JediUnitEvent getIpError;
    public final JediUnitEvent getSecUidError;
    public final JediIntEvent loadingState;
    public final JediFloatEvent notEnoughStorageSpace;
    public final JediUnitEvent qrCodeContentEncryptError;
    public final JediUnitEvent qrCodeTimeout;
    public final JediUnitEvent receiverSocketTimeoutError;
    public final JediUnitEvent retryDraftTrans;
    public final JediUnitEvent senderSocketError;
    public final JediUnitEvent startSocketServerError;
    public final JediUnitEvent toConnectPage;
    public final JediUnitEvent toDoingPage;
    public final C693630R2o<C1382410ly8> toEnsurePage;
    public final JediUnitEvent toQRCodePage;
    public final JediUnitEvent transEnd;
    public final JediPairEvent<C1382510lyI, DraftTransStatus> transStatus;
    public final JediUnitEvent tryAgainLaterDialog;
    public final JediUnitEvent unavailableIpError;
    public final JediBooleanEvent updateEnsureEnable;
    public final C693630R2o<Bitmap> updateQrCode;

    private Object[] getObjects() {
        return new Object[]{this.finish, this.loadingState, this.dataSourceError, this.toQRCodePage, this.getIpError, this.getSecUidError, this.genSecretKeyError, this.startSocketServerError, this.qrCodeContentEncryptError, this.genQrCodeError, this.updateQrCode, this.qrCodeTimeout, this.connectSuccess, this.toConnectPage, this.toEnsurePage, this.updateEnsureEnable, this.allDraftMigrated, this.toDoingPage, this.transStatus, this.transEnd, this.notEnoughStorageSpace, this.retryDraftTrans, this.senderSocketError, this.unavailableIpError, this.receiverSocketTimeoutError, this.tryAgainLaterDialog};
    }

    public final DraftTransState copy(JediBooleanEvent finish, JediIntEvent loadingState, JediUnitEvent dataSourceError, JediUnitEvent toQRCodePage, JediUnitEvent getIpError, JediUnitEvent getSecUidError, JediUnitEvent genSecretKeyError, JediUnitEvent startSocketServerError, JediUnitEvent qrCodeContentEncryptError, JediUnitEvent genQrCodeError, C693630R2o<Bitmap> updateQrCode, JediUnitEvent qrCodeTimeout, JediUnitEvent connectSuccess, JediUnitEvent toConnectPage, C693630R2o<C1382410ly8> toEnsurePage, JediBooleanEvent updateEnsureEnable, JediUnitEvent allDraftMigrated, JediUnitEvent toDoingPage, JediPairEvent<C1382510lyI, DraftTransStatus> transStatus, JediUnitEvent transEnd, JediFloatEvent notEnoughStorageSpace, JediUnitEvent retryDraftTrans, JediUnitEvent senderSocketError, JediUnitEvent unavailableIpError, JediUnitEvent receiverSocketTimeoutError, JediUnitEvent tryAgainLaterDialog) {
        Intrinsics.checkNotNullParameter(finish, "finish");
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Intrinsics.checkNotNullParameter(dataSourceError, "dataSourceError");
        Intrinsics.checkNotNullParameter(toQRCodePage, "toQRCodePage");
        Intrinsics.checkNotNullParameter(getIpError, "getIpError");
        Intrinsics.checkNotNullParameter(getSecUidError, "getSecUidError");
        Intrinsics.checkNotNullParameter(genSecretKeyError, "genSecretKeyError");
        Intrinsics.checkNotNullParameter(startSocketServerError, "startSocketServerError");
        Intrinsics.checkNotNullParameter(qrCodeContentEncryptError, "qrCodeContentEncryptError");
        Intrinsics.checkNotNullParameter(genQrCodeError, "genQrCodeError");
        Intrinsics.checkNotNullParameter(updateQrCode, "updateQrCode");
        Intrinsics.checkNotNullParameter(qrCodeTimeout, "qrCodeTimeout");
        Intrinsics.checkNotNullParameter(connectSuccess, "connectSuccess");
        Intrinsics.checkNotNullParameter(toConnectPage, "toConnectPage");
        Intrinsics.checkNotNullParameter(toEnsurePage, "toEnsurePage");
        Intrinsics.checkNotNullParameter(updateEnsureEnable, "updateEnsureEnable");
        Intrinsics.checkNotNullParameter(allDraftMigrated, "allDraftMigrated");
        Intrinsics.checkNotNullParameter(toDoingPage, "toDoingPage");
        Intrinsics.checkNotNullParameter(transStatus, "transStatus");
        Intrinsics.checkNotNullParameter(transEnd, "transEnd");
        Intrinsics.checkNotNullParameter(notEnoughStorageSpace, "notEnoughStorageSpace");
        Intrinsics.checkNotNullParameter(retryDraftTrans, "retryDraftTrans");
        Intrinsics.checkNotNullParameter(senderSocketError, "senderSocketError");
        Intrinsics.checkNotNullParameter(unavailableIpError, "unavailableIpError");
        Intrinsics.checkNotNullParameter(receiverSocketTimeoutError, "receiverSocketTimeoutError");
        Intrinsics.checkNotNullParameter(tryAgainLaterDialog, "tryAgainLaterDialog");
        return new DraftTransState(finish, loadingState, dataSourceError, toQRCodePage, getIpError, getSecUidError, genSecretKeyError, startSocketServerError, qrCodeContentEncryptError, genQrCodeError, updateQrCode, qrCodeTimeout, connectSuccess, toConnectPage, toEnsurePage, updateEnsureEnable, allDraftMigrated, toDoingPage, transStatus, transEnd, notEnoughStorageSpace, retryDraftTrans, senderSocketError, unavailableIpError, receiverSocketTimeoutError, tryAgainLaterDialog);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DraftTransState) {
            return CheckNpe.checkEqual(((DraftTransState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("DraftTransState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final JediUnitEvent getAllDraftMigrated() {
        return this.allDraftMigrated;
    }

    public final JediUnitEvent getConnectSuccess() {
        return this.connectSuccess;
    }

    public final JediUnitEvent getDataSourceError() {
        return this.dataSourceError;
    }

    public final JediBooleanEvent getFinish() {
        return this.finish;
    }

    public final JediUnitEvent getGenQrCodeError() {
        return this.genQrCodeError;
    }

    public final JediUnitEvent getGenSecretKeyError() {
        return this.genSecretKeyError;
    }

    public final JediUnitEvent getGetIpError() {
        return this.getIpError;
    }

    public final JediUnitEvent getGetSecUidError() {
        return this.getSecUidError;
    }

    public final JediIntEvent getLoadingState() {
        return this.loadingState;
    }

    public final JediFloatEvent getNotEnoughStorageSpace() {
        return this.notEnoughStorageSpace;
    }

    public final JediUnitEvent getQrCodeContentEncryptError() {
        return this.qrCodeContentEncryptError;
    }

    public final JediUnitEvent getQrCodeTimeout() {
        return this.qrCodeTimeout;
    }

    public final JediUnitEvent getReceiverSocketTimeoutError() {
        return this.receiverSocketTimeoutError;
    }

    public final JediUnitEvent getRetryDraftTrans() {
        return this.retryDraftTrans;
    }

    public final JediUnitEvent getSenderSocketError() {
        return this.senderSocketError;
    }

    public final JediUnitEvent getStartSocketServerError() {
        return this.startSocketServerError;
    }

    public final JediUnitEvent getToConnectPage() {
        return this.toConnectPage;
    }

    public final JediUnitEvent getToDoingPage() {
        return this.toDoingPage;
    }

    public final C693630R2o<C1382410ly8> getToEnsurePage() {
        return this.toEnsurePage;
    }

    public final JediUnitEvent getToQRCodePage() {
        return this.toQRCodePage;
    }

    public final JediUnitEvent getTransEnd() {
        return this.transEnd;
    }

    public final JediPairEvent<C1382510lyI, DraftTransStatus> getTransStatus() {
        return this.transStatus;
    }

    public final JediUnitEvent getTryAgainLaterDialog() {
        return this.tryAgainLaterDialog;
    }

    public final JediUnitEvent getUnavailableIpError() {
        return this.unavailableIpError;
    }

    public final JediBooleanEvent getUpdateEnsureEnable() {
        return this.updateEnsureEnable;
    }

    public final C693630R2o<Bitmap> getUpdateQrCode() {
        return this.updateQrCode;
    }

    public DraftTransState() {
        this(new JediBooleanEvent(false), new JediIntEvent(0), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new C693630R2o(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_4444)), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new C693630R2o(new C1382410ly8("", -1, "android")), new JediBooleanEvent(false), new JediUnitEvent(), new JediUnitEvent(), new JediPairEvent(new Pair(null, DraftTransStatus.IDLE)), new JediUnitEvent(), new JediFloatEvent(0.0f), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent(), new JediUnitEvent());
    }

    public DraftTransState(JediBooleanEvent finish, JediIntEvent loadingState, JediUnitEvent dataSourceError, JediUnitEvent toQRCodePage, JediUnitEvent getIpError, JediUnitEvent getSecUidError, JediUnitEvent genSecretKeyError, JediUnitEvent startSocketServerError, JediUnitEvent qrCodeContentEncryptError, JediUnitEvent genQrCodeError, C693630R2o<Bitmap> updateQrCode, JediUnitEvent qrCodeTimeout, JediUnitEvent connectSuccess, JediUnitEvent toConnectPage, C693630R2o<C1382410ly8> toEnsurePage, JediBooleanEvent updateEnsureEnable, JediUnitEvent allDraftMigrated, JediUnitEvent toDoingPage, JediPairEvent<C1382510lyI, DraftTransStatus> transStatus, JediUnitEvent transEnd, JediFloatEvent notEnoughStorageSpace, JediUnitEvent retryDraftTrans, JediUnitEvent senderSocketError, JediUnitEvent unavailableIpError, JediUnitEvent receiverSocketTimeoutError, JediUnitEvent tryAgainLaterDialog) {
        Intrinsics.checkNotNullParameter(finish, "finish");
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        Intrinsics.checkNotNullParameter(dataSourceError, "dataSourceError");
        Intrinsics.checkNotNullParameter(toQRCodePage, "toQRCodePage");
        Intrinsics.checkNotNullParameter(getIpError, "getIpError");
        Intrinsics.checkNotNullParameter(getSecUidError, "getSecUidError");
        Intrinsics.checkNotNullParameter(genSecretKeyError, "genSecretKeyError");
        Intrinsics.checkNotNullParameter(startSocketServerError, "startSocketServerError");
        Intrinsics.checkNotNullParameter(qrCodeContentEncryptError, "qrCodeContentEncryptError");
        Intrinsics.checkNotNullParameter(genQrCodeError, "genQrCodeError");
        Intrinsics.checkNotNullParameter(updateQrCode, "updateQrCode");
        Intrinsics.checkNotNullParameter(qrCodeTimeout, "qrCodeTimeout");
        Intrinsics.checkNotNullParameter(connectSuccess, "connectSuccess");
        Intrinsics.checkNotNullParameter(toConnectPage, "toConnectPage");
        Intrinsics.checkNotNullParameter(toEnsurePage, "toEnsurePage");
        Intrinsics.checkNotNullParameter(updateEnsureEnable, "updateEnsureEnable");
        Intrinsics.checkNotNullParameter(allDraftMigrated, "allDraftMigrated");
        Intrinsics.checkNotNullParameter(toDoingPage, "toDoingPage");
        Intrinsics.checkNotNullParameter(transStatus, "transStatus");
        Intrinsics.checkNotNullParameter(transEnd, "transEnd");
        Intrinsics.checkNotNullParameter(notEnoughStorageSpace, "notEnoughStorageSpace");
        Intrinsics.checkNotNullParameter(retryDraftTrans, "retryDraftTrans");
        Intrinsics.checkNotNullParameter(senderSocketError, "senderSocketError");
        Intrinsics.checkNotNullParameter(unavailableIpError, "unavailableIpError");
        Intrinsics.checkNotNullParameter(receiverSocketTimeoutError, "receiverSocketTimeoutError");
        Intrinsics.checkNotNullParameter(tryAgainLaterDialog, "tryAgainLaterDialog");
        this.finish = finish;
        this.loadingState = loadingState;
        this.dataSourceError = dataSourceError;
        this.toQRCodePage = toQRCodePage;
        this.getIpError = getIpError;
        this.getSecUidError = getSecUidError;
        this.genSecretKeyError = genSecretKeyError;
        this.startSocketServerError = startSocketServerError;
        this.qrCodeContentEncryptError = qrCodeContentEncryptError;
        this.genQrCodeError = genQrCodeError;
        this.updateQrCode = updateQrCode;
        this.qrCodeTimeout = qrCodeTimeout;
        this.connectSuccess = connectSuccess;
        this.toConnectPage = toConnectPage;
        this.toEnsurePage = toEnsurePage;
        this.updateEnsureEnable = updateEnsureEnable;
        this.allDraftMigrated = allDraftMigrated;
        this.toDoingPage = toDoingPage;
        this.transStatus = transStatus;
        this.transEnd = transEnd;
        this.notEnoughStorageSpace = notEnoughStorageSpace;
        this.retryDraftTrans = retryDraftTrans;
        this.senderSocketError = senderSocketError;
        this.unavailableIpError = unavailableIpError;
        this.receiverSocketTimeoutError = receiverSocketTimeoutError;
        this.tryAgainLaterDialog = tryAgainLaterDialog;
    }
}
