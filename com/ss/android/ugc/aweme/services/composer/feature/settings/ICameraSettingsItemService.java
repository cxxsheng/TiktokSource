package com.ss.android.ugc.aweme.services.composer.feature.settings;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes47.dex */
public interface ICameraSettingsItemService {
    Function2<List<ISettingsItem<? extends Object, ? extends Object>>, ISettingsStorage, Unit> items();

    String tag();
}
