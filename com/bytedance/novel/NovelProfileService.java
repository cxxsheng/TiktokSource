package com.bytedance.novel;

import X.C10OL;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.novelapi.NovelPluginUtil;
import com.bytedance.novel.open_novel_api.profile.INovelProfileService;
import com.bytedance.novel.setting.NovelMineCollectionConfig;
import com.bytedance.novel.setting.NovelMineCollectionSetting;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class NovelProfileService implements INovelProfileService {
    public static final Companion LIZ = new Companion(0);
    public static final Lazy<String> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(82));
    public static volatile NovelProfileService LIZJ;

    public static NovelProfileService LJFF() {
        if (LIZJ == null) {
            synchronized (NovelProfileService.class) {
                if (LIZJ == null) {
                    LIZJ = new NovelProfileService();
                }
            }
        }
        return LIZJ;
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public static INovelProfileService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelProfileService.class, false);
        if (serviceFromMap != null) {
            return (INovelProfileService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.bytedance.novel.open_novel_api.profile.INovelProfileService
    public final boolean LIZ() {
        NovelMineCollectionSetting.LIZ.getClass();
        Boolean boolLIZIZ = ((NovelMineCollectionConfig) NovelMineCollectionSetting.LIZJ.getValue()).LIZIZ();
        if (boolLIZIZ != null) {
            return boolLIZIZ.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.novel.open_novel_api.profile.INovelProfileService
    public final boolean LIZIZ() {
        NovelMineCollectionSetting.LIZ.getClass();
        Boolean boolLIZ = ((NovelMineCollectionConfig) NovelMineCollectionSetting.LIZJ.getValue()).LIZ();
        if (boolLIZ != null) {
            return boolLIZ.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.novel.open_novel_api.profile.INovelProfileService
    public final void LIZLLL() {
        LIZ.getClass();
        ALog.i(LIZIZ.getValue(), "preload novel plugin ");
        NovelPluginUtil.LIZJ();
    }

    @Override // com.bytedance.novel.open_novel_api.profile.INovelProfileService
    public final boolean goToCollectSubTab(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C10OL.LIZIZ(context, enterFrom, Boolean.FALSE, false, 11);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    @Override // com.bytedance.novel.open_novel_api.profile.INovelProfileService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.content.Context r9, org.json.JSONObject r10, kotlin.jvm.functions.Function2<? super java.lang.Boolean, java.lang.Object, kotlin.Unit> r11) throws org.json.JSONException {
        /*
            r8 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.bytedance.novel.NovelProfileService$Companion r0 = com.bytedance.novel.NovelProfileService.LIZ
            r0.getClass()
            kotlin.Lazy<java.lang.String> r0 = com.bytedance.novel.NovelProfileService.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "novelAuthorizeApp"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            if (r9 == 0) goto L49
            boolean r0 = r9 instanceof android.app.Activity
            if (r0 == 0) goto L41
            android.app.Activity r9 = (android.app.Activity) r9
        L1f:
            java.lang.String r6 = "message"
            r7 = 0
            java.lang.String r3 = "result"
            if (r9 == 0) goto La5
            java.lang.String r1 = "name"
            java.lang.String r0 = ""
            java.lang.String r5 = r10.optString(r1, r0)
            java.lang.String r0 = "toutiao"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L5e
            com.bytedance.novel.auth.NovelTouTiaoAuthHandler r0 = new com.bytedance.novel.auth.NovelTouTiaoAuthHandler
            r0.<init>(r9, r11)
            com.bytedance.novel.auth.JsbTouTiaoAuth r0 = r0.LIZJ
            r0.auth()
            return
        L41:
            boolean r0 = r9 instanceof android.app.Application
            if (r0 != 0) goto L49
            boolean r0 = r9 instanceof android.app.Service
            if (r0 == 0) goto L4d
        L49:
            r9 = 0
            goto L1f
        L4b:
            if (r9 == 0) goto L49
        L4d:
            boolean r0 = r9 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L49
            android.content.ContextWrapper r9 = (android.content.ContextWrapper) r9
            android.content.Context r9 = r9.getBaseContext()
            boolean r0 = r9 instanceof android.app.Activity
            if (r0 == 0) goto L4b
            android.app.Activity r9 = (android.app.Activity) r9
            goto L1f
        L5e:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r1.put(r3, r7)
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r3 = "name :"
            r0.append(r3)
            r0.append(r5)
            java.lang.String r2 = " is error"
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.put(r6, r0)
            r11.invoke(r4, r1)
            com.bytedance.novel.NovelProfileService$Companion r0 = com.bytedance.novel.NovelProfileService.LIZ
            r0.getClass()
            kotlin.Lazy<java.lang.String> r0 = com.bytedance.novel.NovelProfileService.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r5)
            r0.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            com.ss.android.agilelogger.ALog.i(r1, r0)
            return
        La5:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            r1.put(r3, r7)
            java.lang.String r0 = "context is null"
            r1.put(r6, r0)
            r11.invoke(r2, r1)
            com.bytedance.novel.NovelProfileService$Companion r0 = com.bytedance.novel.NovelProfileService.LIZ
            r0.getClass()
            kotlin.Lazy<java.lang.String> r0 = com.bytedance.novel.NovelProfileService.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "novelAuthorizeApp activity is null"
            com.ss.android.agilelogger.ALog.i(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.novel.NovelProfileService.LIZJ(android.content.Context, org.json.JSONObject, kotlin.jvm.functions.Function2):void");
    }

    @Override // com.bytedance.novel.open_novel_api.profile.INovelProfileService
    public final void deleteBookFormCollection(final Activity activity, final String str, final int i, final Function1<? super Boolean, Unit> function1) {
        Lazy lazy = NovelPluginUtil.LIZ;
        NovelPluginUtil.LIZ(new Function1<INovelService, Unit>() { // from class: com.bytedance.novel.NovelProfileService.deleteBookFormCollection.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(INovelService iNovelService) {
                INovelService it = iNovelService;
                Intrinsics.checkNotNullParameter(it, "it");
                if (!it.isInit()) {
                    it.init(AppContextManager.INSTANCE.getApplicationContext());
                }
                it.deleteBookFormCollection(activity, str, i, function1);
                return Unit.INSTANCE;
            }
        }, AFLambdaS415S0000000_2.get$arr$(16), activity, "delete_book", "", "");
    }
}
