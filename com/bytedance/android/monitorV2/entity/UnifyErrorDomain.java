package com.bytedance.android.monitorV2.entity;

/* loaded from: classes26.dex */
public enum UnifyErrorDomain {
    AnnieXUnifyErrorDomainReserved(99999999),
    AnnieXUnifyErrorDomainContainerInit(33000000),
    AnnieXUnifyErrorDomainContainerPlugin(35000000),
    AnnieXUnifyErrorDomainContainerJSB(37000000),
    AnnieXUnifyErrorDomainEngineWeb(47000000),
    AnnieXUnifyErrorDomainEngineLynx(50000000),
    AnnieXUnifyErrorDomainResourceLoader(63000000),
    AnnieXUnifyErrorDomainFetch(65000000),
    AnnieXUnifyErrorDomainStaticResource(67000000),
    AnnieXUnifyErrorDomainJS(70000000);

    public final int errorDomain;

    public final int getErrorDomain() {
        return this.errorDomain;
    }

    UnifyErrorDomain(int i) {
        this.errorDomain = i;
    }
}
