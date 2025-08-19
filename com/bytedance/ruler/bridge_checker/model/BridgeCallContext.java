package com.bytedance.ruler.bridge_checker.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public final class BridgeCallContext {
    public final String LIZ;
    public final ContainerType LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    public enum ContainerType {
        Lynx("lynx"),
        WebView("webview"),
        MiniApp("timor"),
        MiniGame("helium");

        public final String str;

        public final String getStr() {
            return this.str;
        }

        ContainerType(String str) {
            this.str = str;
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[bridgeName=");
        sb.append(this.LIZ);
        sb.append(",type=");
        sb.append(this.LIZIZ);
        sb.append(",module=");
        sb.append(this.LIZJ);
        sb.append(",namespace=");
        sb.append(this.LIZLLL);
        sb.append(",url=");
        sb.append(this.LJ);
        sb.append(",appId=");
        sb.append(this.LJFF);
        sb.append(",path=");
        sb.append(this.LJI);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public BridgeCallContext(String str, ContainerType containerType, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = containerType;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
