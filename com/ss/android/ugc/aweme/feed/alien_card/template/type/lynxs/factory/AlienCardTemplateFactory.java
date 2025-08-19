package com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory;

import X.AbstractC1674240tYp;
import X.C794602wn;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public final class AlienCardTemplateFactory extends AbsAlienCardFactory {
    public static AlienCardTemplateFactory LJJ() {
        return new AlienCardTemplateFactory();
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.DEFAULT;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new AbstractC1674240tYp() { // from class: X.02wo
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final boolean LJIJJ(Aweme aweme) {
        Map<Function1<Aweme, Boolean>, BusinessIdModel> map = C794602wn.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (entry.getValue() != BusinessIdModel.DEFAULT) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Set setEntrySet = linkedHashMap.entrySet();
        if ((setEntrySet instanceof Collection) && setEntrySet.isEmpty()) {
            return true;
        }
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            if (((Boolean) ((Function1) ((Map.Entry) it.next()).getKey()).invoke(aweme)).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
