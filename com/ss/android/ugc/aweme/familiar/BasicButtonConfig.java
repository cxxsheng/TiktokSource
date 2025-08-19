package com.ss.android.ugc.aweme.familiar;

import java.io.Serializable;

/* loaded from: classes11.dex */
public class BasicButtonConfig implements Serializable {
    public BtnAction action;
    public Integer visibility;

    public final BtnAction getAction() {
        return this.action;
    }

    public final Integer getVisibility() {
        return this.visibility;
    }

    public final void setAction(BtnAction btnAction) {
        this.action = btnAction;
    }

    public final void setVisibility(Integer num) {
        this.visibility = num;
    }
}
