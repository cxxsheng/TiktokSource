package com.ss.android.ugc.aweme.im.sdk.chat.model.plog;

/* loaded from: classes29.dex */
public abstract class PlogStreamContent extends PlogItemBaseContent {
    public abstract PlogStreamContent cloneByText(String str);

    public abstract String getStreamString();

    public abstract String getTextOnly();

    public abstract void setStreamString(String str);
}
