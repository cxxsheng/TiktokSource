package com.bytedance.ies.ugc.aweme.novelapi.container;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.bytedance.aweme.novel.api.container.INovelContainerService;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceProxy;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_api.container.INovelContainer;
import com.bytedance.novel.open_novel_api.feed.INovelHomepageFragment;
import com.bytedance.novel.open_novel_impl.service.NovelHomepageServiceDefault;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class NovelContainerService implements INovelContainerService {
    public static final Lazy<String> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(50));
    public static volatile NovelContainerService LIZIZ;

    /* loaded from: classes12.dex */
    public static final class a {
    }

    public static NovelContainerService LIZJ() {
        if (LIZIZ == null) {
            synchronized (NovelContainerService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new NovelContainerService();
                }
            }
        }
        return LIZIZ;
    }

    public static INovelContainerService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelContainerService.class, false);
        if (serviceFromMap != null) {
            return (INovelContainerService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.bytedance.aweme.novel.api.container.INovelContainerService
    public final void onLoadStart(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        NovelServiceProxy.LIZ().onLoadStart(uri, context);
    }

    @Override // com.bytedance.aweme.novel.api.container.INovelContainerService
    public final void onLoadSuccess(Uri uri, Context context) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        NovelServiceProxy.LIZ().onLoadSuccess(uri, context);
    }

    @Override // com.bytedance.aweme.novel.api.container.INovelContainerService
    public final void LIZ(Uri uri, Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if ((context instanceof IMainActivity) && (context instanceof Activity)) {
            if (fragment == null) {
                fragment = NovelHomepageServiceDefault.LIZ().getFragmentInMainTab((Activity) context);
            }
            Lazy<String> lazy = LIZ;
            String value = lazy.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onContainerCreate] ");
            sb.append(fragment);
            sb.append(' ');
            ALog.i(value, StringBuilderCache.release(sb));
            INovelService iNovelServiceLIZ = NovelServiceProxy.LIZ();
            Intrinsics.checkNotNull(fragment);
            iNovelServiceLIZ.onContainerCreate(uri, fragment);
            if ((fragment instanceof INovelHomepageFragment) && (fragment instanceof INovelContainer)) {
                String value2 = lazy.getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[onContainerCreate] INovelContainer ");
                sb2.append(fragment);
                ALog.i(value2, StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (!(context instanceof AppCompatActivity)) {
            return;
        }
        String value3 = LIZ.getValue();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[onContainerCreate] ");
        sb3.append(context);
        ALog.i(value3, StringBuilderCache.release(sb3));
        NovelServiceProxy.LIZ().onContainerCreate(uri, context);
    }
}
