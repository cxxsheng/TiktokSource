package com.google.gson;

/* loaded from: classes21.dex */
public final class JsonSyntaxException extends JsonParseException {
    public static final long serialVersionUID = 1;

    public JsonSyntaxException(String str) {
        super(str);
    }

    public JsonSyntaxException(Throwable th) {
        super(th);
    }

    public JsonSyntaxException(String str, Throwable th) {
        super(str, th);
    }
}
