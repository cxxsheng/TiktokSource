package com.ss.android.ugc.aweme.qrcode.data;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class QRStyleItemBean implements Serializable {
    public boolean isCreateCell;
    public final QRStyleModel styleModel;

    public final QRStyleModel getStyleModel() {
        return this.styleModel;
    }

    public final boolean isCreateCell() {
        return this.isCreateCell;
    }

    public final UrlModel getQRUrl() {
        return this.styleModel.getQRImgModel();
    }

    public final boolean isAigc() {
        return this.styleModel.isAigc();
    }

    public final String getCellId() {
        if (this.isCreateCell) {
            return "create";
        }
        String id = this.styleModel.getId();
        if (id.length() == 0) {
            return "unknown";
        }
        return id;
    }

    public final boolean isSupportDelete() {
        AiQRCodeStruct aigcQR;
        if (!this.styleModel.isAigc() || (aigcQR = this.styleModel.getAigcQR()) == null || aigcQR.getType() != 0) {
            return false;
        }
        return true;
    }

    public final void setCreateCell(boolean z) {
        this.isCreateCell = z;
    }

    public QRStyleItemBean(QRStyleModel styleModel) {
        Intrinsics.checkNotNullParameter(styleModel, "styleModel");
        this.styleModel = styleModel;
    }
}
