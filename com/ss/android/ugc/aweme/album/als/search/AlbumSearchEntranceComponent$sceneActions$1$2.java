package com.ss.android.ugc.aweme.album.als.search;

import X.C526060KdN;
import X.C526220Kdd;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModel;
import com.ss.android.ugc.aweme.shortvideo.model.AlbumSearchTagModelKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public /* synthetic */ class AlbumSearchEntranceComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AlbumSearchEntranceComponent$sceneActions$1$2(Object obj) {
        super(0, obj, AlbumSearchEntranceComponent.class, "goSearchPageWithQuery", "goSearchPageWithQuery()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String tagText;
        C526060KdN value;
        Map<String, C526220Kdd> map;
        C526060KdN value2;
        Map<String, C526220Kdd> map2;
        AlbumSearchEntranceComponent albumSearchEntranceComponent = (AlbumSearchEntranceComponent) this.receiver;
        AlbumSearchTagModel albumSearchTagModel = albumSearchEntranceComponent.u0().LIZ.invoke().g5;
        if (albumSearchTagModel != null) {
            tagText = albumSearchTagModel.getTagText();
        } else {
            tagText = null;
        }
        if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel) && tagText != null && !StringsKt__StringsKt.isBlank(tagText) && (value2 = ((ChooseMediaViewModel) albumSearchEntranceComponent.c.getValue(albumSearchEntranceComponent, AlbumSearchEntranceComponent.l[1])).p.getValue()) != null && (map2 = value2.LIZLLL) != null && map2.containsKey("全部")) {
            AlbumSearchEntranceComponent.s0(albumSearchEntranceComponent, "全部", null, 2);
            return;
        }
        if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel) && tagText != null && !StringsKt__StringsKt.isBlank(tagText) && (value = ((ChooseMediaViewModel) albumSearchEntranceComponent.c.getValue(albumSearchEntranceComponent, AlbumSearchEntranceComponent.l[1])).p.getValue()) != null && (map = value.LIZLLL) != null && map.containsKey(tagText)) {
            AlbumSearchEntranceComponent.s0(albumSearchEntranceComponent, tagText, null, 2);
        } else if (AlbumSearchTagModelKt.LIZ(albumSearchTagModel) && tagText != null && !StringsKt__StringsKt.isBlank(tagText)) {
            AlbumSearchEntranceComponent.s0(albumSearchEntranceComponent, null, tagText, 1);
        } else {
            AlbumSearchEntranceComponent.s0(albumSearchEntranceComponent, null, null, 3);
        }
    }
}
