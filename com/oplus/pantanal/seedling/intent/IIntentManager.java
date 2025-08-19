package com.oplus.pantanal.seedling.intent;

import android.content.Context;
import com.oplus.pantanal.seedling.bean.SeedlingIntent;
import java.util.List;

/* loaded from: classes43.dex */
public interface IIntentManager {

    public static final class DefaultImpls {
    }

    void registerResultCallBack(Context context, String[] strArr);

    int sendSeedling(Context context, SeedlingIntent seedlingIntent, IIntentResultCallBack iIntentResultCallBack);

    int sendSeedlings(Context context, List<SeedlingIntent> list);

    void unRegisterResultCallBack(Context context);
}
