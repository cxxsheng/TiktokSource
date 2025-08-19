package com.ss.android.ugc.aweme.setting.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PushPermissionGuideDialogData {
    public String content;
    public String negButtonText;
    public String posButtonText;
    public PushPermissionGuideResponse response;
    public String title;
    public int topImageResourceId;

    private Object[] getObjects() {
        return new Object[]{this.title, this.content, this.posButtonText, this.negButtonText, Integer.valueOf(this.topImageResourceId), this.response};
    }

    public final PushPermissionGuideDialogData copy(String title, String content, String posButtonText, String negButtonText, int i, PushPermissionGuideResponse response) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(posButtonText, "posButtonText");
        Intrinsics.checkNotNullParameter(negButtonText, "negButtonText");
        Intrinsics.checkNotNullParameter(response, "response");
        return new PushPermissionGuideDialogData(title, content, posButtonText, negButtonText, i, response);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PushPermissionGuideDialogData) {
            return CheckNpe.checkEqual(((PushPermissionGuideDialogData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PushPermissionGuideDialogData:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getContent() {
        return this.content;
    }

    public final String getNegButtonText() {
        return this.negButtonText;
    }

    public final String getPosButtonText() {
        return this.posButtonText;
    }

    public final PushPermissionGuideResponse getResponse() {
        return this.response;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getTopImageResourceId() {
        return this.topImageResourceId;
    }

    public final void setTopImageResourceId(int i) {
        this.topImageResourceId = i;
    }

    public final void setContent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.content = str;
    }

    public final void setNegButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.negButtonText = str;
    }

    public final void setPosButtonText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.posButtonText = str;
    }

    public final void setResponse(PushPermissionGuideResponse pushPermissionGuideResponse) {
        Intrinsics.checkNotNullParameter(pushPermissionGuideResponse, "<set-?>");
        this.response = pushPermissionGuideResponse;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public PushPermissionGuideDialogData(String title, String content, String posButtonText, String negButtonText, int i, PushPermissionGuideResponse response) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(posButtonText, "posButtonText");
        Intrinsics.checkNotNullParameter(negButtonText, "negButtonText");
        Intrinsics.checkNotNullParameter(response, "response");
        this.title = title;
        this.content = content;
        this.posButtonText = posButtonText;
        this.negButtonText = negButtonText;
        this.topImageResourceId = i;
        this.response = response;
    }
}
