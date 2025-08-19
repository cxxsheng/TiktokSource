package com.bytedance.kmp.aweme;

import X.C367110EKs;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class WebcastImageContent {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<WebcastImageContent> serializer() {
            return C367110EKs.LIZ;
        }
    }

    public WebcastImageContent() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public WebcastImageContent(int i, Long l, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367110EKs.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
    }
}
