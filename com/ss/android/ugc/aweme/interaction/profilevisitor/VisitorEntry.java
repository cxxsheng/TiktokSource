package com.ss.android.ugc.aweme.interaction.profilevisitor;

import X.AbstractC19403210ot;
import X.AnonymousClass1164;
import X.C0W1X;
import X.C19512111Fk;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.center.CardType;
import com.ss.android.ugc.aweme.profile.center.EntryIds;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.Card;
import com.ss.ugc.aweme.Entry;
import com.ss.ugc.aweme.PersonalCenterStruct;
import com.ss.ugc.aweme.ProfileInfoStruct;
import com.ss.ugc.aweme.SimpleUserStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class VisitorEntry extends AbstractC19403210ot {
    public static volatile VisitorEntry LIZLLL;
    public final Lazy LIZJ;

    public static VisitorEntry LJFF() {
        if (LIZLLL == null) {
            synchronized (VisitorEntry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new VisitorEntry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final int getId() {
        return EntryIds.VISITOR.getValue();
    }

    public VisitorEntry() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("familiar_visitor_show_times_");
        sb.append(AccountProxyService.userService().getCurUserId());
        StringBuilderCache.release(sb);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(464));
        AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL();
    }

    @Subscribe
    public final void onChangeProfileVisitorStatusEvent(C0W1X event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Entry entryLIZLLL = LIZLLL();
        if (entryLIZLLL != null) {
            event.getClass();
            LIZIZ(entryLIZLLL, CardType.GRID.getValue(), this.LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.center.AbsBaseEntryItem, com.ss.android.ugc.aweme.profile.center.IEntryItem
    public final void LIZIZ(Entry entryInfo, int i, User user) {
        Entry entry;
        String extraParam;
        String string;
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        ProfileInfoStruct profileInfoStruct;
        PersonalCenterStruct personalCenterStruct;
        Card diamondCard;
        List<Entry> entryList;
        Object next;
        Intrinsics.checkNotNullParameter(entryInfo, "entryInfo");
        super.LIZIZ(entryInfo, i, user);
        if (user != null) {
            C19512111Fk.LIZIZ.getLastNewVisitorCount(user);
        }
        if (user != null && (profileInfoStruct = user.getProfileInfoStruct()) != null && (personalCenterStruct = profileInfoStruct.getPersonalCenterStruct()) != null && (diamondCard = personalCenterStruct.getDiamondCard()) != null && (entryList = diamondCard.getEntryList()) != null) {
            Iterator<T> it = entryList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Integer id = ((Entry) next).getId();
                    int value = EntryIds.VISITOR.getValue();
                    if (id != null && id.intValue() == value) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            entry = (Entry) next;
        } else {
            entry = null;
        }
        Json json = Json.INSTANCE;
        if (entry != null) {
            extraParam = entry.getExtraParam();
        } else {
            extraParam = null;
        }
        JSONObject jSONObjectString2JSONObject = json.string2JSONObject(extraParam);
        if (jSONObjectString2JSONObject != null) {
            string = JSONObjectProtectorUtils.getString(jSONObjectString2JSONObject, "visitor_user");
        } else {
            string = null;
        }
        List list = (List) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<List<? extends SimpleUserStruct>>() { // from class: X.0Fg2
        }.getType());
        if (list != null) {
            CollectionsKt___CollectionsKt.first((List<? extends Object>) list);
        }
        View viewLIZ = LIZ(CardType.GRID.getValue());
        if (viewLIZ != null && (draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.l3__res_0x7f0a5192)) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
            genericDraweeHierarchy.setRoundingParams(null);
        }
    }
}
