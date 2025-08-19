package com.lynx.tasm.navigator;

import android.text.TextUtils;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.Map;
import java.util.Stack;
import java.util.WeakHashMap;

/* loaded from: classes46.dex */
public class LynxNavigator {
    public static LynxNavigator lynxNavigator = new LynxNavigator();
    public LynxSchemaInterceptor interceptor;
    public Stack<LynxCardManager> cardManagerStack = new Stack<>();
    public Map<LynxHolder, LynxCardManager> pageMap = new WeakHashMap();
    public int capacity = UserPublishActiveness.INVALID_VALUE;

    public static LynxNavigator inst() {
        return lynxNavigator;
    }

    public void goBack() {
        LynxCardManager currentCardManager = getCurrentCardManager();
        if (currentCardManager != null) {
            currentCardManager.pop();
        }
    }

    public LynxCardManager getCurrentCardManager() {
        Stack<LynxCardManager> stack = this.cardManagerStack;
        if (stack != null && !stack.isEmpty()) {
            return this.cardManagerStack.peek();
        }
        return null;
    }

    public LynxNavigator setMaxCapacity(int i) {
        this.capacity = i;
        return this;
    }

    public LynxNavigator setSchemaInterceptor(LynxSchemaInterceptor lynxSchemaInterceptor) {
        this.interceptor = lynxSchemaInterceptor;
        return this;
    }

    public void registerLynxHolder(LynxHolder lynxHolder) {
        registerLynxHolder(lynxHolder, null);
    }

    public boolean onBackPressed(LynxHolder lynxHolder) {
        LynxCardManager currentCardManager = getCurrentCardManager();
        if (currentCardManager != null) {
            return currentCardManager.onBackPressed();
        }
        return false;
    }

    public void onEnterBackground(LynxHolder lynxHolder) {
        LynxCardManager currentCardManager = getCurrentCardManager();
        if (currentCardManager != null) {
            currentCardManager.onEnterBackground();
        }
    }

    public void onEnterForeground(LynxHolder lynxHolder) {
        LynxCardManager currentCardManager = getCurrentCardManager();
        if (currentCardManager != null) {
            currentCardManager.onEnterForeground();
        }
    }

    public void registerRoute(ReadableMap readableMap) {
        LynxCardManager currentCardManager = getCurrentCardManager();
        if (currentCardManager != null) {
            currentCardManager.registerRoute(readableMap);
        }
    }

    public void unRegisterLynxHolder(LynxHolder lynxHolder) {
        LynxCardManager lynxCardManagerRemove = this.pageMap.remove(lynxHolder);
        if (lynxCardManagerRemove != null) {
            lynxCardManagerRemove.onDestroy();
            Iterator<LynxCardManager> it = this.cardManagerStack.iterator();
            while (it.hasNext()) {
                if (it.next() == lynxCardManagerRemove) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public void replace(String str, Map<String, Object> map) {
        LynxCardManager currentCardManager;
        if (!TextUtils.isEmpty(str) && (currentCardManager = getCurrentCardManager()) != null) {
            currentCardManager.replace(str, map);
        }
    }

    public void navigate(String str, Map<String, Object> map) {
        LynxCardManager currentCardManager;
        if (!TextUtils.isEmpty(str)) {
            LynxSchemaInterceptor lynxSchemaInterceptor = this.interceptor;
            if ((lynxSchemaInterceptor == null || !lynxSchemaInterceptor.intercept(str, map)) && (currentCardManager = getCurrentCardManager()) != null) {
                currentCardManager.push(str, map);
            }
        }
    }

    public void registerLynxHolder(LynxHolder lynxHolder, LynxView lynxView) {
        LynxCardManager lynxCardManager = new LynxCardManager(lynxHolder, this.capacity);
        if (lynxView != null) {
            lynxCardManager.registerInitLynxView(lynxView);
        }
        this.cardManagerStack.push(lynxCardManager);
        this.pageMap.put(lynxHolder, lynxCardManager);
    }
}
