package com.bytedance.bdlocation.utils.background;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class BackgroundProvider {
    public List<Callback> mCallback = new ArrayList();
    public volatile boolean isEnterBackground = true;

    public interface Callback {
        void onAppBackgroundSwitch(boolean z);
    }

    public List<Callback> getCallback() {
        return this.mCallback;
    }

    public boolean isBackground() {
        return this.isEnterBackground;
    }

    public void addCallback(Callback callback) {
        List<Callback> list = this.mCallback;
        if (list != null) {
            list.add(callback);
        }
    }

    public void setCallback(List<Callback> list) {
        if (list != null) {
            this.mCallback = list;
        }
    }

    public void onAppBackgroundSwitch(boolean z) {
        this.isEnterBackground = z;
        List<Callback> list = this.mCallback;
        if (list != null && list.size() > 0) {
            for (int i = 0; i < this.mCallback.size(); i++) {
                if (this.mCallback.get(i) != null) {
                    this.mCallback.get(i).onAppBackgroundSwitch(z);
                }
            }
        }
    }
}
