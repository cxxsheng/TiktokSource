package com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.grassparams.dylitegrassparams;

import X.C1025720cgp;
import X.C1026570ciC;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.ugc.aweme.JumpTabInfoStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECDyliteCommerceComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ECDyliteCommerceComponent";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        List<JumpTabInfoStruct> list;
        super.onResume();
        Aweme currentAweme = getCurrentAweme();
        Aweme currentAweme2 = getCurrentAweme();
        JumpTabInfoStruct jumpTabInfoStruct = null;
        if (currentAweme2 != null && (list = currentAweme2.jumpTabInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((JumpTabInfoStruct) next).id, "homepage_mall")) {
                    jumpTabInfoStruct = next;
                    break;
                }
            }
            jumpTabInfoStruct = jumpTabInfoStruct;
        }
        C1026570ciC c1026570ciCLJJZ = LJJZ(jumpTabInfoStruct);
        String eventType = ((FeedParam) this.j.getValue()).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        C1025720cgp.LIZ = currentAweme;
        C1025720cgp.LIZIZ = c1026570ciCLJJZ;
        C1025720cgp.LIZJ = eventType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECDyliteCommerceComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 134));
    }

    public static C1026570ciC LJJZ(JumpTabInfoStruct jumpTabInfoStruct) {
        String str;
        String str2;
        if (jumpTabInfoStruct != null) {
            str = jumpTabInfoStruct.id;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "homepage_mall") && (str2 = jumpTabInfoStruct.clientExtra) != null) {
            try {
                return (C1026570ciC) GsonProtectorUtils.fromJson(new Gson(), str2, new TypeToken<C1026570ciC>() { // from class: X.03X3
                }.getType());
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vid16.gra.dyl13.ecd14", "gmaltabex", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        List<JumpTabInfoStruct> list;
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Aweme currentAweme = getCurrentAweme();
        Aweme currentAweme2 = getCurrentAweme();
        JumpTabInfoStruct jumpTabInfoStruct = null;
        if (currentAweme2 != null && (list = currentAweme2.jumpTabInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((JumpTabInfoStruct) next).id, "homepage_mall")) {
                    jumpTabInfoStruct = next;
                    break;
                }
            }
            jumpTabInfoStruct = jumpTabInfoStruct;
        }
        C1026570ciC c1026570ciCLJJZ = LJJZ(jumpTabInfoStruct);
        String eventType = ((FeedParam) this.j.getValue()).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        C1025720cgp.LIZ = currentAweme;
        C1025720cgp.LIZIZ = c1026570ciCLJJZ;
        C1025720cgp.LIZJ = eventType;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        List<JumpTabInfoStruct> list;
        super.onPageSelected(i);
        Aweme currentAweme = getCurrentAweme();
        Aweme currentAweme2 = getCurrentAweme();
        JumpTabInfoStruct jumpTabInfoStruct = null;
        if (currentAweme2 != null && (list = currentAweme2.jumpTabInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((JumpTabInfoStruct) next).id, "homepage_mall")) {
                    jumpTabInfoStruct = next;
                    break;
                }
            }
            jumpTabInfoStruct = jumpTabInfoStruct;
        }
        C1026570ciC c1026570ciCLJJZ = LJJZ(jumpTabInfoStruct);
        String eventType = ((FeedParam) this.j.getValue()).getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        C1025720cgp.LIZ = currentAweme;
        C1025720cgp.LIZIZ = c1026570ciCLJJZ;
        C1025720cgp.LIZJ = eventType;
    }
}
