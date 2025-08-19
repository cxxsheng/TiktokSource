package com.bytedance.webx;

import X.AbstractC822500W8f;
import com.bytedance.webx.WebXEnv;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes14.dex */
public class ContainerConfig {
    public final Set<Class<? extends AbstractC822500W8f>> LIZ;
    public HashMap<Class<? extends AbstractC822500W8f>, WebXEnv.IExtensionCreateListener> LIZIZ;
    public IContainer LIZJ;

    public static class Builder {
        public final ContainerConfig LIZ = new ContainerConfig(0);

        public ContainerConfig build() {
            return this.LIZ;
        }

        public Builder assignContainer(IContainer iContainer) {
            this.LIZ.LIZJ = iContainer;
            return this;
        }

        public Builder addExtension(Class<? extends AbstractC822500W8f> cls) {
            if (cls == null) {
                return this;
            }
            this.LIZ.LIZ.add(cls);
            return this;
        }

        public Builder addExtension(Class<? extends AbstractC822500W8f> cls, WebXEnv.IExtensionCreateListener iExtensionCreateListener) {
            if (cls == null) {
                return this;
            }
            this.LIZ.LIZ.add(cls);
            ContainerConfig containerConfig = this.LIZ;
            if (containerConfig.LIZIZ == null) {
                containerConfig.LIZIZ = new HashMap<>();
            }
            this.LIZ.LIZIZ.put(cls, iExtensionCreateListener);
            return this;
        }
    }

    public ContainerConfig() {
        this.LIZ = new LinkedHashSet();
    }

    public /* synthetic */ ContainerConfig(int i) {
        this();
    }
}
