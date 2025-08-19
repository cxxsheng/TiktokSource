package com.ss.android.ugc.aweme.contact.synccontactnames.view;

import X.C13461058m;
import X.C19440310us;
import X.C2227308hI;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserLiteStruct;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class SyncContactFriendNamesDialogAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Function1<? super String, Boolean> a;
    public Function2<? super String, ? super Boolean, Unit> b;
    public List<UserLiteStruct> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<UserLiteStruct> list = this.c;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LLLLIL(List<UserLiteStruct> list) {
        boolean z;
        this.c = list;
        if (list != null) {
            for (User user : list) {
                Function2<? super String, ? super Boolean, Unit> function2 = this.b;
                if (function2 != null) {
                    String uid = user.getUid();
                    String remarkName = user.getRemarkName();
                    if (remarkName != null && !StringsKt__StringsKt.isBlank(remarkName)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    function2.invoke(uid, Boolean.valueOf(z));
                }
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0a9f, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C13461058m(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS939S0100000_2(this, 23));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        UserLiteStruct userLiteStruct;
        C13461058m c13461058m;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<UserLiteStruct> list = this.c;
        String uid = null;
        if (list != null) {
            userLiteStruct = (UserLiteStruct) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            userLiteStruct = null;
        }
        if ((holder instanceof C13461058m) && (c13461058m = (C13461058m) holder) != null) {
            Function1<? super String, Boolean> function1 = this.a;
            if (function1 != null) {
                if (userLiteStruct != null) {
                    uid = userLiteStruct.getUid();
                }
                zBooleanValue = function1.invoke(uid).booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (userLiteStruct != null) {
                c13461058m.g = userLiteStruct;
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(userLiteStruct.getAvatarThumb()));
                lightenImageRequestBuilderLoad.callerId("sync_contact_friend_names_dialog_item");
                lightenImageRequestBuilderLoad.into(c13461058m.b);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.display();
                DuxTextView duxTextView = c13461058m.c;
                if (duxTextView != null) {
                    duxTextView.setText(userLiteStruct.getNickname());
                }
                DuxTextView duxTextView2 = c13461058m.d;
                if (duxTextView2 != null) {
                    duxTextView2.setText(C19440310us.LIZ(userLiteStruct.mkey));
                }
                View view = c13461058m.f;
                if (view != null) {
                    view.requestLayout();
                }
                DuxCheckBox duxCheckBox = c13461058m.e;
                if (duxCheckBox != null) {
                    duxCheckBox.setChecked(zBooleanValue);
                }
            }
        }
    }
}
