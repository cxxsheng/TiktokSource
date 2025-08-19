package com.ss.android.ugc.aweme.feed.play;

import X.C0G81;
import X.C140D;
import X.C140V;
import X.C140W;
import X.C19470910zo;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedGlobalUnwatchStateMachine implements IUnwatchStateMachine<String>, IAccountService.ILoginOrLogoutListener {
    public static final FollowFeedGlobalUnwatchStateMachine b;
    public static final Object c;
    public static final C140D<C0G81<String>, Object> d;
    public final /* synthetic */ C140V a;

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final void LIZ(LifecycleOwner lifecycleOwner, C140W<String> listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.LIZ(lifecycleOwner, listener);
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final void LIZJ(C140W<String> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.LIZJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "FollowFeedGlobalUnwatchStateMachine";
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public void onPlayEvent(IUnwatchStateMachine.WatchedScene scene, Aweme aweme) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a.onPlayEvent(scene, aweme);
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public void onPlayEvent(IUnwatchStateMachine.WatchedScene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a.onPlayEvent(scene, str);
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final Set<C19470910zo<String>> query(String str) {
        return this.a.query(str);
    }

    /* loaded from: classes14.dex */
    public static final class FIFOMaxSizeSet<T> extends LinkedHashSet<T> {
        public final int maxSize;

        public FIFOMaxSizeSet() {
            this(UserPublishActiveness.INVALID_VALUE);
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final /* bridge */ int size() {
            return getSize();
        }

        public FIFOMaxSizeSet(int i) {
            this.maxSize = i;
        }

        @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(T t2) {
            if (size() == this.maxSize) {
                Iterator<T> it = iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                if (it.hasNext()) {
                    remove(it.next());
                }
            }
            return super.add(t2);
        }
    }

    public FollowFeedGlobalUnwatchStateMachine() {
        IUnwatchStateMachine.K1.getClass();
        this.a = new C140V();
    }

    static {
        FollowFeedGlobalUnwatchStateMachine followFeedGlobalUnwatchStateMachine = new FollowFeedGlobalUnwatchStateMachine();
        b = followFeedGlobalUnwatchStateMachine;
        AccountService.LIZLLL().addLoginOrLogoutListener(followFeedGlobalUnwatchStateMachine);
        SettingsManager settingsManager = SettingsManager.getInstance();
        int iIntValue = LivePhotoEditExperiments.DEFAULT;
        Integer numValueOf = Integer.valueOf(settingsManager.getIntValue("follow_feed_global_duplicate_max_cache", LivePhotoEditExperiments.DEFAULT));
        if (numValueOf.intValue() > 0) {
            iIntValue = numValueOf.intValue();
        }
        c = new Object();
        d = new C140D<>(iIntValue);
    }

    public static Set LIZLLL() {
        Set setKeySet = ((ConcurrentHashMap) d.LIZIZ).keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = setKeySet.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((C0G81) it.next()).LIZ);
        }
        return linkedHashSet;
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final boolean LIZIZ(Object obj, String str) {
        return this.a.LIZIZ(obj, str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        if (!z) {
            return;
        }
        if (i != 2 && i != 3) {
            return;
        }
        this.a.LJI();
    }
}
