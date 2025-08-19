package com.oplus.pantanal.seedling.intelligent;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes43.dex */
public final class a implements IIntelligent {
    public static final Lazy<a> a = LazyKt__LazyJVMKt.lazy(C0192a.a);

    public static final class b {
    }

    public static ContentProviderClient LIZ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1233298955);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    /* renamed from: com.oplus.pantanal.seedling.intelligent.a$a, reason: collision with other inner class name */
    public static final class C0192a extends Lambda implements Function0<a> {
        public static final C0192a a = new C0192a();

        public C0192a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a invoke() {
            return new a();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:0|2|(1:4)|5|(1:7)(20:32|(0)(1:36)|(1:10)(1:31)|11|(1:13)|14|(1:16)|17|(1:19)|20|(1:22)|23|(3:25|(1:27)(1:30)|28)|29|47|37|(1:39)|40|43|(2:45|46)(1:49))|8|(0)(0)|11|(0)|14|(0)|17|(0)|20|(0)|23|(0)|29|47|37|(0)|40|43|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0147, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0148, code lost:
    
        r9 = kotlin.ResultKt.createFailure(r0);
        kotlin.Result.m1866constructorimpl(r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013b A[Catch: all -> 0x0147, TryCatch #0 {all -> 0x0147, blocks: (B:37:0x0118, B:39:0x013b, B:40:0x0143), top: B:47:0x0118 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    @Override // com.oplus.pantanal.seedling.intelligent.IIntelligent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateIntelligentData(android.content.Context r11, com.oplus.pantanal.seedling.intelligent.IntelligentData r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.intelligent.a.updateIntelligentData(android.content.Context, com.oplus.pantanal.seedling.intelligent.IntelligentData):void");
    }
}
