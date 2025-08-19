package com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser;

import X.C13OU;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class AwemeTypeParser implements C13OU {
    public static final AwemeTypeParser LIZ = new AwemeTypeParser();
    public static final IAwemeService LIZIZ = AwemeService.LJIJI();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((AwemeTypeParser$enableAwemeTypeList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.video.simkit.picker.portrait.parser.AwemeTypeParser$enableAwemeTypeList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            String string;
            List listSplit$default;
            String enableAwemeTypeConfig = PlayerSettingCenter.getEnableAwemeTypeConfig();
            if (enableAwemeTypeConfig != null && (string = StringsKt__StringsKt.trim((CharSequence) enableAwemeTypeConfig).toString()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList.add(StringsKt__StringsKt.trim((CharSequence) it.next()).toString());
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((String) next).length() > 0) {
                        arrayList2.add(next);
                    }
                }
                return arrayList2;
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
    });

    @Override // X.C13OU
    public final String key() {
        return "aweme_type";
    }

    @Override // X.C13OU
    public final String parseAndNormalize(String str) {
        String string;
        Aweme awemeById;
        IAwemeService iAwemeService = LIZIZ;
        if (iAwemeService == null || (awemeById = iAwemeService.getAwemeById(str)) == null || (string = Integer.valueOf(awemeById.getAwemeType()).toString()) == null) {
            string = "0";
        }
        if (!((List) LIZJ.getValue()).contains(string)) {
            return "0";
        }
        return string;
    }
}
