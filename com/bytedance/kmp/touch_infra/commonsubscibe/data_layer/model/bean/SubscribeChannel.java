package com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean;

import X.C0F9I;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SubscribeChannel {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;

    public static final class Companion {
        public final KSerializer<SubscribeChannel> serializer() {
            return C0F9I.LIZ;
        }
    }

    public SubscribeChannel() {
    }

    public final Object clone() {
        SubscribeChannel subscribeChannel = new SubscribeChannel();
        subscribeChannel.LIZ = this.LIZ;
        subscribeChannel.LIZIZ = this.LIZIZ;
        subscribeChannel.LIZJ = this.LIZJ;
        subscribeChannel.LIZLLL = this.LIZLLL;
        subscribeChannel.LJ = this.LJ;
        return subscribeChannel;
    }

    public SubscribeChannel(int i, int i2, int i3, String str, String str2, String str3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0F9I.LIZIZ);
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
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = 0;
        } else {
            this.LIZLLL = i2;
        }
        if ((i & 16) == 0) {
            this.LJ = 0;
        } else {
            this.LJ = i3;
        }
    }
}
