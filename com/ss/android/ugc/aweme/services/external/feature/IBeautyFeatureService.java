package com.ss.android.ugc.aweme.services.external.feature;

import X.C0GDR;
import com.ss.android.ugc.aweme.services.external.feature.beauty.IBeautyConfigureProxies;
import com.ss.android.ugc.aweme.services.external.feature.beauty.IBeautyManagerProxies;
import com.ss.android.ugc.aweme.services.external.feature.beauty.IBeautyPanelProxies;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes47.dex */
public interface IBeautyFeatureService {

    public static final class DefaultImpls {
    }

    IBeautyManagerProxies.DataManager createDataManager(String str, IBeautyConfigureProxies.BeautyFilterConfig beautyFilterConfig, IBeautyManagerProxies.PersistenceManager persistenceManager, Function0<? extends C0GDR> function0);

    IBeautyConfigureProxies.GlobalContext provideBeautyContext();

    int provideBeautyNodeType();

    IBeautyManagerProxies.DataSyncManager provideDataSyncManager();

    IBeautyPanelProxies.PanelViewFactory providePanelViewFactory(IBeautyManagerProxies.DataManager dataManager, IBeautyPanelProxies.PanelViewEventTracker panelViewEventTracker, Function1<? super IBeautyConfigureProxies.PanelViewConfigure, Unit> function1);
}
