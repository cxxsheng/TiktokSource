package com.ss.android.ugc.aweme.face2face.v2;

import X.C2227308hI;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public class BaseF2FUserViewHolder extends RecyclerView.ViewHolder {
    public Face2FaceUser a;
    public final Lazy b;

    public Function1<List<? extends Face2FaceUser>, Unit> i2() {
        return null;
    }

    public void onPageSelected(int i) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseF2FUserViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS526S0200000_1(itemView, this, 24));
    }

    public void h2(Face2FaceUser face2FaceUser) {
        User user;
        User user2;
        String uri;
        UrlModel avatarMedium;
        Face2FaceUser face2FaceUser2 = this.a;
        String uri2 = null;
        if (face2FaceUser2 != null) {
            user = face2FaceUser2.user;
        } else {
            user = null;
        }
        this.a = face2FaceUser;
        if (face2FaceUser != null && (user2 = face2FaceUser.user) != null) {
            UrlModel avatarMedium2 = user2.getAvatarMedium();
            if (avatarMedium2 != null) {
                uri = avatarMedium2.getUri();
            } else {
                uri = null;
            }
            if (user != null && (avatarMedium = user.getAvatarMedium()) != null) {
                uri2 = avatarMedium.getUri();
            }
            if (!Intrinsics.areEqual(uri, uri2)) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user2.getAvatarMedium()));
                lightenImageRequestBuilderLoad.with(this.itemView.getContext());
                lightenImageRequestBuilderLoad.into((SmartImageView) this.b.getValue());
                lightenImageRequestBuilderLoad.display();
            }
        }
    }
}
