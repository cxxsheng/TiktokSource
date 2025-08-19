package com.ss.android.ugc.aweme.closefriends.relation.logic;

import X.AnonymousClass1174;
import X.AnonymousClass1175;
import X.AnonymousClass1179;
import X.C03WC;
import X.C10W3;
import X.C10W4;
import X.C117F;
import X.C117I;
import X.C117M;
import X.C1919730zwm;
import X.C382220Erx;
import X.C382230Ery;
import X.C382270Es2;
import X.InterfaceC1402490mUW;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import com.ss.android.ugc.aweme.closefriends.relation.event.CloseFriendsEventCenter;
import com.ss.android.ugc.aweme.closefriends.relation.logic.CloseFriendsChangeWidget;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS614S0200000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public final class CloseFriendsChangeWidget implements InterfaceC1402490mUW, ByteXGenericLifecycleObserver {
    public final C10W3 a;
    public User b;
    public boolean c;
    public AnonymousClass1179 d;
    public Disposable e;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        AnonymousClass1179 anonymousClass1179 = this.d;
        if (anonymousClass1179 != null) {
            anonymousClass1179.dispose();
        }
        this.d = null;
        this.c = false;
        if (this.a.LJII != null) {
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.117E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lifecycle lifecycle;
                    LifecycleOwner lifecycleOwner = this.a.a.LJII;
                    if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                        lifecycle.removeObserver(this.a);
                    }
                }
            });
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
    }

    @Override // X.InterfaceC1402490mUW
    public final void LIZ() {
        FragmentActivity fragmentActivity;
        User user = this.b;
        if (user == null) {
            return;
        }
        if (this.c) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postRequest, ");
            sb.append(C1919730zwm.LIZ(user));
            sb.append(", isRequesting skip");
            C117I.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        if (this.a.LJFF && user.getCloseFriendType() == 3 && CloseFriendsRelationService.LIZIZ.getTwoWayCloseFriendEnable()) {
            Activity topActivity = ActivityStack.getTopActivity();
            if ((topActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) topActivity) != null) {
                C117I.LIZIZ("show alert before remove mutual");
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                BrandService brandService = BrandService.INSTANCE;
                brandService.getClass();
                String string = brandService.getString("移除密友关系后，你将不再看到对方发布的密友{social_brand}", BrandService.LIZIZ);
                duxActionSheetBuilder.LIZ = null;
                duxActionSheetBuilder.LIZIZ = string;
                duxActionSheetBuilder.addHighlightAction("移除密友", new ALambdaS614S0200000_38(this, user, 2));
                duxActionSheetBuilder.build().show(fragmentActivity.getSupportFragmentManager(), "");
                return;
            }
            C117I.LIZIZ("getTopActivity is not FragmentActivity, skip show alert");
        }
        LIZJ(user);
    }

    public final void LIZLLL(int i) {
        User user = this.b;
        if (user == null) {
            return;
        }
        user.setCloseFriendType(i);
        user.setIsCloseFriend(ObjectExtKt.toInt(C117F.LIZ(i)));
    }

    public CloseFriendsChangeWidget(C10W3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        if (config.LJI) {
            C382220Erx c382220ErxLIZ = C382230Ery.LIZ(new ALambdaS922S0100000_38(this, 205));
            PublishSubject<C382270Es2> publishSubject = CloseFriendsEventCenter.LIZ;
            this.e = CloseFriendsEventCenter.LIZIZ(c382220ErxLIZ, new ALambdaS922S0100000_38(this, 204));
        }
        if (config.LJII != null) {
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.117B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lifecycle lifecycle;
                    LifecycleOwner lifecycleOwner = this.a.a.LJII;
                    if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                        lifecycle.addObserver(this.a);
                    }
                }
            });
            Disposable disposable = this.e;
            if (disposable != null) {
                C03WC.LIZIZ(disposable, config.LJII);
            }
        }
    }

    @Override // X.InterfaceC1402490mUW
    public final void LIZIZ(User user) {
        String uid;
        String uid2 = user.getUid();
        User user2 = this.b;
        if (user2 != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        if (!Intrinsics.areEqual(uid2, uid)) {
            AnonymousClass1179 anonymousClass1179 = this.d;
            if (anonymousClass1179 != null) {
                anonymousClass1179.dispose();
            }
            this.d = null;
            this.c = false;
        }
        this.b = user;
        if (user.getCloseFriendType() > 0 && user.getIsCloseFriend() == 0) {
            user.setIsCloseFriend(ObjectExtKt.toInt(C117F.LIZ(user.getCloseFriendType())));
        } else if (user.getCloseFriendType() == 0 && user.getIsCloseFriend() == 1) {
            user.setCloseFriendType(1);
        }
        LJ(C117F.LIZIZ(user.getCloseFriendType()), false);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus] */
    public final void LIZJ(User user) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postRequest, ");
        sb.append(C1919730zwm.LIZ(user));
        C117I.LIZIZ(StringBuilderCache.release(sb));
        this.c = true;
        int i = 1 ^ (C117F.LIZ(user.getCloseFriendType()) ? 1 : 0);
        String uid = user.getUid();
        ALambdaS511S0200000_38 aLambdaS511S0200000_38 = new ALambdaS511S0200000_38(this, user, 15);
        AnonymousClass1174 anonymousClass1174 = new AnonymousClass1174();
        aLambdaS511S0200000_38.invoke(anonymousClass1174);
        final String str = "";
        if (uid == null) {
            uid = "";
        }
        AnonymousClass1175 anonymousClass1175 = new AnonymousClass1175(uid, i, anonymousClass1174);
        String uid2 = user.getUid();
        if (uid2 != null) {
            str = uid2;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = CloseFriendRelationStatus.None;
        final Ref.IntRef intRef = new Ref.IntRef();
        AnonymousClass1179 anonymousClass1179 = new AnonymousClass1179(anonymousClass1175, new C117M() { // from class: X.1176
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [T, com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus] */
            @Override // X.C117M
            public final void LIZ(C117N resp) {
                String uid3;
                int closeFriendType;
                Intrinsics.checkNotNullParameter(resp, "resp");
                String str2 = str;
                User user2 = this.b;
                if (user2 != null) {
                    uid3 = user2.getUid();
                } else {
                    uid3 = null;
                }
                if (!Intrinsics.areEqual(str2, uid3)) {
                    return;
                }
                this.LIZLLL(resp.LIZ.LIZJ.getValue());
                CloseFriendsChangeWidget closeFriendsChangeWidget = this;
                if (closeFriendsChangeWidget.a.LJIIJ) {
                    Ref.IntRef intRef2 = intRef;
                    User user3 = closeFriendsChangeWidget.b;
                    if (user3 != null) {
                        closeFriendType = user3.getCloseFriendType();
                    } else {
                        closeFriendType = 0;
                    }
                    intRef2.element = closeFriendType;
                    User user4 = this.b;
                    if (user4 != null) {
                        user4.setCloseFriendType(resp.LIZ.LIZJ.getValue());
                    }
                    Ref.ObjectRef<CloseFriendRelationStatus> objectRef2 = objectRef;
                    ?? r2 = resp.LIZ.LIZJ;
                    objectRef2.element = r2;
                    this.LJ(r2, true);
                }
                C117M c117m = this.a.LJIIIIZZ;
                if (c117m != null) {
                    c117m.LIZ(resp);
                }
            }

            @Override // X.C117M
            public final void LIZIZ(C117N resp) {
                String uid3;
                Intrinsics.checkNotNullParameter(resp, "resp");
                CloseFriendsChangeWidget closeFriendsChangeWidget = this;
                closeFriendsChangeWidget.c = false;
                String str2 = str;
                User user2 = closeFriendsChangeWidget.b;
                if (user2 != null) {
                    uid3 = user2.getUid();
                } else {
                    uid3 = null;
                }
                if (!Intrinsics.areEqual(str2, uid3)) {
                    return;
                }
                CloseFriendsChangeWidget closeFriendsChangeWidget2 = this;
                if (!closeFriendsChangeWidget2.a.LJI) {
                    closeFriendsChangeWidget2.LIZLLL(resp.LIZ.LIZJ.getValue());
                    this.LJ(resp.LIZ.LIZJ, true);
                }
                C117M c117m = this.a.LJIIIIZZ;
                if (c117m != null) {
                    c117m.LIZIZ(resp);
                }
            }

            @Override // X.C117M
            public final void LIZJ(C117K error) {
                String uid3;
                Intrinsics.checkNotNullParameter(error, "error");
                CloseFriendsChangeWidget closeFriendsChangeWidget = this;
                closeFriendsChangeWidget.c = false;
                String str2 = str;
                User user2 = closeFriendsChangeWidget.b;
                if (user2 != null) {
                    uid3 = user2.getUid();
                } else {
                    uid3 = null;
                }
                if (!Intrinsics.areEqual(str2, uid3)) {
                    return;
                }
                this.LIZLLL(error.LIZIZ.getValue());
                if (this.a.LJIIJ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCloseFriendChangeFailed, rollback closeFriendType -> ");
                    sb2.append(intRef.element);
                    C117I.LIZIZ(StringBuilderCache.release(sb2));
                    this.LJ(error.LIZIZ, true);
                }
                C117M c117m = this.a.LJIIIIZZ;
                if (c117m != null) {
                    c117m.LIZJ(error);
                }
            }
        });
        anonymousClass1179.LIZIZ();
        this.d = anonymousClass1179;
    }

    public final void LJ(CloseFriendRelationStatus closeFriendRelationStatus, boolean z) {
        String uid;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateStatus, ");
            User user = this.b;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            sb.append(uid);
            sb.append(" -> ");
            sb.append(closeFriendRelationStatus);
            C117I.LIZIZ(StringBuilderCache.release(sb));
        }
        Function1<C10W4, Unit> function1 = this.a.LJIIIZ;
        if (function1 != null) {
            function1.invoke(new C10W4(closeFriendRelationStatus));
        }
    }
}
