package com.bytedance.lynx.hybrid.resource.config;

import X.C1563270qfq;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public class TaskConfig {
    public static final /* synthetic */ KProperty[] LJIJ;
    public C1563270qfq LIZ;
    public int LIZIZ;
    public long LIZJ;
    public Integer LIZLLL;
    public boolean LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public HybridContext LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public final Lazy LJIILLIIL;
    public String LJIIZILJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TaskConfig.class), "customParams", "getCustomParams()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LJIJ = new KProperty[]{propertyReference1Impl};
    }

    public TaskConfig() {
        this(0);
    }

    public final Map<String, Object> getCustomParams() {
        Lazy lazy = this.LJIILLIIL;
        KProperty[] kPropertyArr = LJIJ;
        return (Map) lazy.getValue();
    }

    public final String getAccessKey() {
        return this.LJIIZILJ;
    }

    public final String getBundle() {
        return this.LJI;
    }

    public final String getChannel() {
        return this.LJFF;
    }

    public final boolean getDisableAssetsLoader() {
        return this.LJIIJ;
    }

    public final boolean getDisableOffline() {
        return this.LJIIJJI;
    }

    public final boolean getEnableCached() {
        return this.LJIILL;
    }

    public final String getGroup() {
        return this.LJII;
    }

    public final HybridContext getHybridContext() {
        return this.LJIIL;
    }

    public final String getResTag() {
        return this.LJIILIIL;
    }

    public final boolean getUseCdnLoader() {
        return this.LJIIIZ;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[accessKey=");
        sb.append(this.LJIIZILJ);
        sb.append(", loaderConfig=");
        sb.append(this.LIZ);
        sb.append(", dynamic=");
        sb.append(this.LIZLLL);
        sb.append(',');
        sb.append("onlyLocal=");
        sb.append(this.LJ);
        sb.append(", channel=");
        sb.append(this.LJFF);
        sb.append(',');
        sb.append("bundle=");
        sb.append(this.LJI);
        sb.append(", group=");
        sb.append(this.LJII);
        sb.append(",cdnUrl=");
        sb.append(this.LJIIIIZZ);
        sb.append(',');
        sb.append("enableCached:");
        sb.append(this.LJIILL);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void setCdnUrl(String str) {
        this.LJIIIIZZ = str;
    }

    public final void setDisableAssetsLoader(boolean z) {
        this.LJIIJ = z;
    }

    public final void setDisableOffline(boolean z) {
        this.LJIIJJI = z;
    }

    public final void setEnableCached(boolean z) {
        this.LJIILL = z;
    }

    public final void setUseCdnLoader(boolean z) {
        this.LJIIIZ = z;
    }

    public /* synthetic */ TaskConfig(int i) {
        this("");
    }

    public TaskConfig(String str) {
        this.LJIIZILJ = str;
        this.LIZ = new C1563270qfq(false);
        this.LIZJ = 1000L;
        this.LJFF = "";
        this.LJI = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = true;
        this.LJIILIIL = "";
        this.LJIILL = true;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy((TaskConfig$customParams$2) new Function0<Map<String, Object>>() { // from class: com.bytedance.lynx.hybrid.resource.config.TaskConfig$customParams$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Object> invoke() {
                return new LinkedHashMap();
            }
        });
    }
}
