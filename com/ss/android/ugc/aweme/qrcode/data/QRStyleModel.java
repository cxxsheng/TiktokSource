package com.ss.android.ugc.aweme.qrcode.data;

import X.C0LXV;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.experiments.QRCodeTemplateConfig;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class QRStyleModel implements Serializable {
    public static final C0LXV Companion = new C0LXV();
    public AiQRCodeStruct aigcQR;
    public UrlModel originQRUrl;
    public final String style;
    public QRCodeTemplateConfig template;

    public final AiQRCodeStruct getAigcQR() {
        return this.aigcQR;
    }

    public final UrlModel getOriginQRUrl() {
        return this.originQRUrl;
    }

    public final String getStyle() {
        return this.style;
    }

    public final QRCodeTemplateConfig getTemplate() {
        return this.template;
    }

    public QRStyleModel() {
        this("origin");
    }

    public final boolean isAigc() {
        return Intrinsics.areEqual(this.style, "aigc");
    }

    public final boolean isOrigin() {
        return Intrinsics.areEqual(this.style, "origin");
    }

    public final String getMobName() {
        String templateTrackEvent;
        if (isAigc()) {
            return "ai_douid";
        }
        QRCodeTemplateConfig qRCodeTemplateConfig = this.template;
        if (qRCodeTemplateConfig != null && (templateTrackEvent = qRCodeTemplateConfig.getTemplateTrackEvent()) != null) {
            return templateTrackEvent;
        }
        return "";
    }

    public final UrlModel getQRImgModel() {
        if (isAigc()) {
            AiQRCodeStruct aiQRCodeStruct = this.aigcQR;
            if (aiQRCodeStruct != null) {
                return aiQRCodeStruct.getQrImageModel();
            }
            return null;
        }
        return this.originQRUrl;
    }

    public final String getTemplateName() {
        QRCodeTemplateConfig qRCodeTemplateConfig;
        String templateTrackEvent;
        if (!Intrinsics.areEqual(this.style, "template") || (qRCodeTemplateConfig = this.template) == null || (templateTrackEvent = qRCodeTemplateConfig.getTemplateTrackEvent()) == null) {
            return "";
        }
        return templateTrackEvent;
    }

    public final String getId() {
        String templateName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.style);
        sb.append('_');
        if (isAigc()) {
            AiQRCodeStruct aiQRCodeStruct = this.aigcQR;
            if (aiQRCodeStruct != null) {
                templateName = aiQRCodeStruct.getId();
            } else {
                templateName = null;
            }
        } else {
            templateName = getTemplateName();
        }
        sb.append(templateName);
        return StringBuilderCache.release(sb);
    }

    public final void setAigcQR(AiQRCodeStruct aiQRCodeStruct) {
        this.aigcQR = aiQRCodeStruct;
    }

    public final void setOriginQRUrl(UrlModel urlModel) {
        this.originQRUrl = urlModel;
    }

    public final void setTemplate(QRCodeTemplateConfig qRCodeTemplateConfig) {
        this.template = qRCodeTemplateConfig;
    }

    public QRStyleModel(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.style = style;
    }
}
