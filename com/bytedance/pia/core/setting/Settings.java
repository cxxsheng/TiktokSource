package com.bytedance.pia.core.setting;

import X.C029N;
import X.C19869612hv;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.utils.GsonUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class Settings {
    public static final Lazy<Settings> LJJIII;
    public static final Lazy<Settings> LJJIIJ;
    public static volatile boolean LJJIIJZLJL;
    public static volatile Settings LJJIIZ;

    @SerializedName("main")
    public final boolean LIZ;

    @SerializedName("boot")
    public final boolean LIZIZ;

    @SerializedName("cache")
    public final boolean LIZJ;

    @SerializedName("worker")
    public final boolean LIZLLL;

    @SerializedName("vanilla_fetch")
    public final boolean LJ;

    @SerializedName("warmup")
    public final boolean LJFF;

    @SerializedName("allow_domains")
    public final List<String> LJI;

    @SerializedName("html_intercept_timeout")
    public final int LJII;

    @SerializedName("features")
    public final Set<String> LJIIIIZZ;

    @SerializedName("page_storage_capacity")
    public final int LJIIIZ;

    @SerializedName("streaming_intercept_timeout")
    public final int LJIIJ;

    @SerializedName("blocked_pages")
    public final List<String> LJIIJJI;

    @SerializedName("url_rules")
    public final List<String> LJIIL;

    @SerializedName("experiment_disable_pia_query")
    public final boolean LJIILIIL;

    @SerializedName("experiment_must_finish_warmup")
    public final boolean LJIILJJIL;

    @SerializedName("enable_add_cache_key")
    public final boolean LJIILL;

    @SerializedName("nsr_v1")
    public final boolean LJIILLIIL;

    @SerializedName("prefetch_v1")
    public final boolean LJIIZILJ;

    @SerializedName("snapshot_v1")
    public final boolean LJIJ;

    @SerializedName("blocked_pages_v1")
    public final List<String> LJIJI;

    @SerializedName("create_runtime_wait")
    public final boolean LJIJJ;

    @SerializedName("create_runtime_wait_internal")
    public final long LJIJJLI;

    @GsonUtils.Exclude
    public final Lazy LJIL;

    @GsonUtils.Exclude
    public final Lazy LJJ;

    @GsonUtils.Exclude
    public final Lazy LJJI;

    @GsonUtils.Exclude
    public final Lazy LJJIFFI;

    @GsonUtils.Exclude
    public final Lazy LJJII;

    public final long LIZIZ() {
        return this.LJIJJLI;
    }

    public final Set<String> LIZJ() {
        return this.LJIIIIZZ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJIIIZ;
    }

    public final int LJFF() {
        return this.LJIIJ;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIJJ;
    }

    public final boolean LJIIJ() {
        return this.LJIILJJIL;
    }

    public final boolean LJIIJJI() {
        return this.LJIILLIIL;
    }

    public final boolean LJIILIIL() {
        return this.LIZ;
    }

    public final boolean LJIILJJIL() {
        return this.LJIILIIL;
    }

    public final boolean LJIILL() {
        return this.LJIIZILJ;
    }

    public final boolean LJIILLIIL() {
        return this.LJIJ;
    }

    public final boolean LJIIZILJ() {
        return this.LJIILL;
    }

    public final boolean LJIJ() {
        return this.LJ;
    }

    public final boolean LJIJI() {
        return this.LJFF;
    }

    public final boolean LJIJJ() {
        return this.LIZLLL;
    }

    @JvmStatic
    public static final Settings LIZ() {
        return C19869612hv.LIZ();
    }

    static {
        new C19869612hv();
        LJJIII = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(296));
        LJJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(297));
        LJJIIJZLJL = true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PiaSettings(enabled=");
        sb.append(LJJIIJZLJL);
        sb.append("): ");
        sb.append(GsonProtectorUtils.toJson(GsonUtils.LIZIZ(), this));
        return StringBuilderCache.release(sb);
    }

    public Settings() {
        this(true, true, true, true, true, true, CollectionsKt__CollectionsKt.emptyList(), 20, SetsKt__SetsKt.setOf((Object[]) new String[]{"prefetch", "nsr", "snapshot", "cache", "streaming", "preload"}), LivePhotoEditExperiments.DEFAULT, 5, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false, false, false, false, false, false, CollectionsKt__CollectionsKt.emptyList(), false, 1500L);
    }

    public final boolean LJIIIZ(Uri uri) {
        if (!LJJIIJZLJL) {
            return true;
        }
        if (!this.LIZ || ((Collection) this.LJJI.getValue()).isEmpty()) {
            return false;
        }
        if (((Collection) this.LJJI.getValue()).contains("*")) {
            return true;
        }
        if (uri == null || !C029N.LIZJ(uri)) {
            return false;
        }
        Collection<String> collection = (Collection) this.LJJI.getValue();
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return false;
        }
        for (String str : collection) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('.');
            sb.append(uri.getHost());
            if (StringsKt__StringsJVMKt.endsWith$default(StringBuilderCache.release(sb), str, false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJIIL(Uri uri) {
        String path;
        if (!LJJIIJZLJL) {
            return false;
        }
        if (uri == null || !this.LIZ || !C029N.LIZJ(uri)) {
            return true;
        }
        if (((List) this.LJJIFFI.getValue()).isEmpty()) {
            return false;
        }
        String host = uri.getHost();
        if (host == null || (path = uri.getPath()) == null) {
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(host);
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        List list = (List) this.LJJIFFI.getValue();
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) it.next(), false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public Settings(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List<String> allowedDomains, int i, Set<String> enabledFeatures, int i2, int i3, List<String> blockedPages, List<String> urlRules, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, List<String> blockedV1Page, boolean z13, long j) {
        Intrinsics.checkNotNullParameter(allowedDomains, "allowedDomains");
        Intrinsics.checkNotNullParameter(enabledFeatures, "enabledFeatures");
        Intrinsics.checkNotNullParameter(blockedPages, "blockedPages");
        Intrinsics.checkNotNullParameter(urlRules, "urlRules");
        Intrinsics.checkNotNullParameter(blockedV1Page, "blockedV1Page");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = z5;
        this.LJFF = z6;
        this.LJI = allowedDomains;
        this.LJII = i;
        this.LJIIIIZZ = enabledFeatures;
        this.LJIIIZ = i2;
        this.LJIIJ = i3;
        this.LJIIJJI = blockedPages;
        this.LJIIL = urlRules;
        this.LJIILIIL = z7;
        this.LJIILJJIL = z8;
        this.LJIILL = z9;
        this.LJIILLIIL = z10;
        this.LJIIZILJ = z11;
        this.LJIJ = z12;
        this.LJIJI = blockedV1Page;
        this.LJIJJ = z13;
        this.LJIJJLI = j;
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 116));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 268));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new Function0<Collection<? extends String>>() { // from class: com.bytedance.pia.core.setting.Settings$safeAllowedDomain$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Collection<? extends String> invoke() {
                if (this.this$0.LJI.contains("*")) {
                    return SetsKt__SetsJVMKt.setOf("*");
                }
                List<String> list = this.this$0.LJI;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (String strRelease : list) {
                    if (!StringsKt__StringsKt.startsWith$default((CharSequence) strRelease, '.', false, 2, (Object) null)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append('.');
                        sb.append(strRelease);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    arrayList.add(strRelease);
                }
                return arrayList;
            }
        });
        this.LJJIFFI = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 40));
        this.LJJII = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 117));
    }
}
