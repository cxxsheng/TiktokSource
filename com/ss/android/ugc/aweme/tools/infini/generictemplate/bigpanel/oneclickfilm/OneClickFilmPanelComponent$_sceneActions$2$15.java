package com.ss.android.ugc.aweme.tools.infini.generictemplate.bigpanel.oneclickfilm;

import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditGenericEffectPanelDefaultSearchWords;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes12.dex */
public /* synthetic */ class OneClickFilmPanelComponent$_sceneActions$2$15 extends FunctionReferenceImpl implements Function0<List<? extends Pair<? extends String, ? extends Long>>> {
    public OneClickFilmPanelComponent$_sceneActions$2$15(Object obj) {
        super(0, obj, OneClickFilmPanelComponent.class, "defaultGuessTag", "defaultGuessTag()Ljava/util/List;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final List<? extends Pair<? extends String, ? extends Long>> invoke() {
        this.receiver.getClass();
        List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) EditGenericEffectPanelDefaultSearchWords.LIZ.getValue(), new String[]{"，"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (String str : listSplit$default) {
            if (str.length() > 0) {
                arrayList.add(new Pair(str, 0L));
            }
        }
        return arrayList;
    }
}
