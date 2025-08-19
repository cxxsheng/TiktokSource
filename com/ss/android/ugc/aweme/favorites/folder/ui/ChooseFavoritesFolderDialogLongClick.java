package com.ss.android.ugc.aweme.favorites.folder.ui;

import X.C10H8;
import X.C19252910Ds;
import X.C817760Vvn;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesApiWrapper;
import com.ss.android.ugc.aweme.favorites.folder.misc.FavoritesMaintainAction;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS261S0300000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class ChooseFavoritesFolderDialogLongClick extends ChooseFavoritesFolderDialog {
    public final IAwemeService awemeService;
    public Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback;

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog
    public Function3<Dialog, Integer, FavoritesFolderInfo, Unit> getCallback() {
        return this.callback;
    }

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog
    public void setCallback(Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "<set-?>");
        this.callback = function3;
    }

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog, com.bytedance.dux.panel.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            textView.setText(C817760Vvn.LJFF(R.string.__res_0x7f117b1e));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseFavoritesFolderDialogLongClick(Context context, Function3<? super Dialog, ? super Integer, ? super FavoritesFolderInfo, Unit> callback) {
        super(context, callback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.awemeService = AwemeService.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.favorites.folder.ui.ChooseFavoritesFolderDialog
    public void addToFavorites(FavoritesFolderInfo folderInfo, int i) {
        int awemeType;
        Intrinsics.checkNotNullParameter(folderInfo, "folderInfo");
        if (folderInfo.isValid()) {
            String str = "";
            C10H8.LJI(folderInfo, Integer.valueOf(i), C19252910Ds.LIZ().LJIJI, "");
            List<String> list = C19252910Ds.LIZ().LIZLLL;
            if (list != null && !list.isEmpty()) {
                String str2 = C19252910Ds.LIZ().LIZLLL.get(0);
                List<? extends Aweme> list2 = C19252910Ds.LIZ().LJ;
                if (list2 != null && !list2.isEmpty()) {
                    Aweme aweme = C19252910Ds.LIZ().LJ.get(0);
                    String name = folderInfo.getName();
                    if (name != null) {
                        str = name;
                    }
                    Long id = folderInfo.getId();
                    if (aweme.getAwemeType() == 17) {
                        awemeType = aweme.getAwemeType();
                    } else {
                        awemeType = 2;
                    }
                    FavoritesApiWrapper.LJ(FavoritesMaintainAction.CREATE, str, str2, Boolean.FALSE, id, awemeType, false).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS261S0300000_38(this, folderInfo, aweme, 6), 48), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 307), 48));
                }
            }
        }
    }
}
