package com.lynx.tasm.service.async;

import android.content.Context;
import com.lynx.tasm.service.async.IPreLayoutContainer;
import java.util.HashMap;

/* loaded from: classes48.dex */
public abstract class IPreLayoutContainerCreator<T extends IPreLayoutContainer> {
    public abstract T createContainer(Context context, HashMap<String, Object> map);

    public String getCreateIdentify() {
        return "";
    }
}
