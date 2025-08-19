package com.ss.android.ugc.aweme.forward.model;

import X.InterfaceC1331780keT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.TwiceVerifyApiServerException;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* loaded from: classes18.dex */
public class ForwardDetail extends BaseResponse implements InterfaceC1331780keT {

    @SerializedName("aweme_info")
    public Aweme aweme;

    @SerializedName("comment_info")
    public Comment comment;

    @SerializedName("second_verify_type")
    public String decision_type;

    @SerializedName("label_info")
    public String labelInfo;
    public String requestId;

    public Aweme getAweme() {
        return this.aweme;
    }

    public Comment getComment() {
        return this.comment;
    }

    public String getLabelInfo() {
        return this.labelInfo;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker
    public <T> T checkValid() {
        checkStatusCode();
        super.checkValid();
        return this;
    }

    private void checkStatusCode() {
        if (this.status_code != 3299) {
            return;
        }
        TwiceVerifyApiServerException twiceVerifyApiServerException = new TwiceVerifyApiServerException(this.status_code);
        twiceVerifyApiServerException.setDecisionConfig(this.decision_type);
        twiceVerifyApiServerException.setErrorMsg(this.status_msg);
        twiceVerifyApiServerException.setPrompt(this.prompts);
        twiceVerifyApiServerException.setResponse(this);
        throw twiceVerifyApiServerException;
    }

    public void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public void setComment(Comment comment) {
        this.comment = comment;
    }

    public void setLabelInfo(String str) {
        this.labelInfo = str;
    }

    @Override // X.InterfaceC1331780keT
    public void setRequestId(String str) {
        Aweme aweme = this.aweme;
        if (aweme != null) {
            aweme.setRequestId(str);
        }
        this.requestId = str;
    }
}
