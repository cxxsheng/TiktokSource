package com.ss.android.ugc.aweme.sticker.repository.api;

import X.C0RVP;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* loaded from: classes2.dex */
public interface IGenericTemplateResourceDownloader {

    public static final class DefaultImpls {
    }

    void LIZ(Effect effect, IFetchEffectListener iFetchEffectListener);

    void LIZIZ(Effect effect, C0RVP c0rvp, boolean z, boolean z2);

    void LIZJ(Effect effect);

    boolean isGenericTemplateReady(GenericTemplate genericTemplate);
}
