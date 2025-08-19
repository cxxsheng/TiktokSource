package com.ss.android.ugc.aweme.search.selection;

import X.ActionModeCallbackC1215510hcw;
import X.C227800nZ;
import android.content.Intent;
import android.net.Uri;
import android.view.ActionMode;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.lang.ref.WeakReference;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchTvSelectionService implements ISearchTvSelectionService {
    public static final SearchTvSelectionService LIZ = new SearchTvSelectionService();
    public static final List<WeakReference<TextView>> LIZIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService
    public final boolean enable() {
        return C227800nZ.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService
    public final void hideSelectionActionMode() {
        ActionModeCallbackC1215510hcw actionModeCallbackC1215510hcw;
        ActionMode actionMode;
        Iterator<WeakReference<TextView>> it = LIZIZ.iterator();
        while (it.hasNext()) {
            TextView textView = it.next().get();
            ActionMode.Callback customSelectionActionModeCallback = null;
            if (textView != null) {
                customSelectionActionModeCallback = textView.getCustomSelectionActionModeCallback();
            }
            if ((customSelectionActionModeCallback instanceof ActionModeCallbackC1215510hcw) && (actionModeCallbackC1215510hcw = (ActionModeCallbackC1215510hcw) customSelectionActionModeCallback) != null && (actionMode = actionModeCallbackC1215510hcw.d) != null) {
                actionMode.finish();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService
    public final ActionMode.Callback setSearchTvSelectionCallback(TextView tv, Function1<? super String, Unit> searchClickCallback, Function1<? super String, Unit> searchShowCallback) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        Intrinsics.checkNotNullParameter(searchClickCallback, "searchClickCallback");
        Intrinsics.checkNotNullParameter(searchShowCallback, "searchShowCallback");
        ((ArrayList) LIZIZ).add(new WeakReference(tv));
        return new ActionModeCallbackC1215510hcw(tv, searchClickCallback, searchShowCallback);
    }

    @Override // com.ss.android.ugc.aweme.search.selection.ISearchTvSelectionService
    public final boolean interceptSearchIntentAndJump(Intent intent, final FragmentActivity activity, final String str, final String str2, final String str3) {
        String action;
        String scheme;
        String host;
        String string;
        String strReplace$default;
        List<String> listSplit$default;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Function1<String, Unit> function1 = new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.search.selection.SearchTvSelectionService.interceptSearchIntentAndJump.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str4) {
                String it = str4;
                Intrinsics.checkNotNullParameter(it, "it");
                FragmentActivity fragmentActivity = activity;
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, "aweme://search");
                smartRouteBuildRoute.withParam("enter_from", str5);
                smartRouteBuildRoute.withParam("keyword", it);
                smartRouteBuildRoute.withParam("search_from", "long_press_search");
                smartRouteBuildRoute.withParam("enter_from_second", str7);
                smartRouteBuildRoute.withParam("needBack2Origin", ProfileManager.VERSION);
                smartRouteBuildRoute.withParam("search_style", LiveAudienceAvatarConfig.DEFAULT);
                smartRouteBuildRoute.withParam("group_id", str6);
                smartRouteBuildRoute.open();
                return Unit.INSTANCE;
            }
        };
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        if (!Intrinsics.areEqual(action, "android.intent.action.SEARCH") || !DeviceUtils.isMiui()) {
            return false;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            Uri data = intent.getData();
            if (data != null) {
                scheme = data.getScheme();
            } else {
                scheme = null;
            }
            sb.append(scheme);
            sb.append("://");
            Uri data2 = intent.getData();
            if (data2 != null) {
                host = data2.getHost();
            } else {
                host = null;
            }
            sb.append(host);
            sb.append('?');
            String strRelease = StringBuilderCache.release(sb);
            Uri data3 = intent.getData();
            if (data3 == null || (string = data3.toString()) == null || (strReplace$default = StringsKt__StringsJVMKt.replace$default(string, strRelease, "", false, 4, (Object) null)) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strReplace$default, new String[]{"&"}, false, 0, 6, (Object) null)) == null || listSplit$default.isEmpty()) {
                return false;
            }
            for (String str4 : listSplit$default) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) "words=", false, 2, (Object) null)) {
                    function1.invoke(StringsKt__StringsJVMKt.replace$default(str4, "words=", "", false, 4, (Object) null));
                    return true;
                }
            }
            return false;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.sel5.act37", "pamiuseaint2", "java/lang/NullPointerException", ProfileManager.VERSION);
            return false;
        } catch (URISyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.sel5.act37", "pamiuseaint2", "java/net/URISyntaxException", ProfileManager.VERSION);
            return false;
        }
    }
}
