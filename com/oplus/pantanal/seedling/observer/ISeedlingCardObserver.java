package com.oplus.pantanal.seedling.observer;

import android.content.Context;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import java.util.List;

/* loaded from: classes43.dex */
public interface ISeedlingCardObserver {
    void onCardObserve(Context context, String str, List<SeedlingCard> list);
}
