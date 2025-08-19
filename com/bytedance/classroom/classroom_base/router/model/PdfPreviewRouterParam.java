package com.bytedance.classroom.classroom_base.router.model;

import android.content.Intent;
import android.os.Bundle;
import com.bytedance.classroom.classroom_base.router.annotation.TargetFragment;
import com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam;
import kotlin.jvm.internal.Intrinsics;

@TargetFragment(name = "com.bytedance.ies.ugc.aweme.classroom.material.preview.PdfPreviewContainerFragment")
/* loaded from: classes14.dex */
public final class PdfPreviewRouterParam extends AbsClassroomRouterParam {
    public final String pdfFilePath;
    public final String pdfName;
    public final String remoteUrl;

    @Override // com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam
    public boolean checkValid() {
        return true;
    }

    public final String getPdfFilePath() {
        return this.pdfFilePath;
    }

    public final String getPdfName() {
        return this.pdfName;
    }

    public final String getRemoteUrl() {
        return this.remoteUrl;
    }

    @Override // com.bytedance.classroom.classroom_base.router.model.abs.AbsClassroomRouterParam
    public void appendBundle(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putString("pdf_name", this.pdfName);
        bundle.putString("pdf_file_path", this.pdfFilePath);
        bundle.putString("remote_url", this.remoteUrl);
    }

    public PdfPreviewRouterParam(Intent intent) {
        String stringExtra;
        String stringExtra2;
        super(intent);
        if (intent != null) {
            stringExtra = intent.getStringExtra("pdf_name");
        } else {
            stringExtra = null;
        }
        this.pdfName = stringExtra;
        if (intent != null) {
            stringExtra2 = intent.getStringExtra("remote_url");
        } else {
            stringExtra2 = null;
        }
        this.remoteUrl = stringExtra2;
        this.pdfFilePath = intent != null ? intent.getStringExtra("pdf_file_path") : null;
    }

    public PdfPreviewRouterParam(String str, String str2, String str3) {
        super(null);
        this.pdfName = str;
        this.remoteUrl = str2;
        this.pdfFilePath = str3;
    }
}
