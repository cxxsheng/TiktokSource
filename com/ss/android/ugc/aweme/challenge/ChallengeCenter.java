package com.ss.android.ugc.aweme.challenge;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.ChallengeWrapper;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class ChallengeCenter implements IChallengeCenter, Serializable {
    public static final Parcelable.Creator<ChallengeCenter> CREATOR = new Parcelable.Creator<ChallengeCenter>() { // from class: X.0Thg
        @Override // android.os.Parcelable.Creator
        public final ChallengeCenter[] newArray(int i) {
            return new ChallengeCenter[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ChallengeCenter createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(ChallengeWrapper.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            HashMap map = new HashMap(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                map.put(ChallengeWrapper.CREATOR.createFromParcel(parcel), Integer.valueOf(parcel.readInt()));
            }
            return new ChallengeCenter(arrayList, map);
        }
    };

    @SerializedName("b")
    public final ArrayList<ChallengeWrapper> challenges;

    @SerializedName("c")
    public final HashMap<ChallengeWrapper, Integer> counter;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ArrayList<ChallengeWrapper> arrayList = this.challenges;
        dest.writeInt(arrayList.size());
        Iterator<ChallengeWrapper> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        HashMap<ChallengeWrapper, Integer> map = this.counter;
        dest.writeInt(map.size());
        for (Map.Entry<ChallengeWrapper, Integer> entry : map.entrySet()) {
            entry.getKey().writeToParcel(dest, i);
            dest.writeInt(entry.getValue().intValue());
        }
    }

    public ChallengeCenter() {
        this(new ArrayList(), new HashMap());
    }

    public void clear() {
        this.challenges.clear();
        this.counter.clear();
    }

    public final ChallengeCenter deepCopyNew() {
        return new ChallengeCenter(new ArrayList(this.challenges), new HashMap(this.counter));
    }

    public List<AVChallenge> getChallenges() {
        ArrayList arrayList = new ArrayList();
        Iterator<ChallengeWrapper> it = this.challenges.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getChallenge());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.challenge.IChallengeCenter
    public ArrayList<AVChallenge> getNonRedundantChallenges() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<ChallengeWrapper> it = this.challenges.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next().getChallenge());
        }
        return new ArrayList<>(linkedHashSet);
    }

    public final void clearViewUserCount() {
        Iterator<ChallengeWrapper> it = this.challenges.iterator();
        while (it.hasNext()) {
            ChallengeWrapper next = it.next();
            next.getChallenge().userCount = 0;
            next.getChallenge().viewCount = 0L;
        }
        for (Map.Entry<ChallengeWrapper, Integer> entry : this.counter.entrySet()) {
            entry.getKey().getChallenge().userCount = 0;
            entry.getKey().getChallenge().viewCount = 0L;
        }
    }

    public void removeChallenge(List<? extends AVChallenge> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            removeChallenge((AVChallenge) it.next());
        }
    }

    public boolean hasChallenge(AVChallenge aVChallenge) {
        if (aVChallenge != null) {
            ArrayList<ChallengeWrapper> arrayList = this.challenges;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator<ChallengeWrapper> it = arrayList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next().getChallenge(), aVChallenge)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ArrayList<AVChallenge> getChallenges(IChallengeCenter.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList<AVChallenge> arrayList = new ArrayList<>();
        ArrayList<ChallengeWrapper> arrayList2 = this.challenges;
        ArrayList arrayList3 = new ArrayList();
        Iterator<ChallengeWrapper> it = arrayList2.iterator();
        while (it.hasNext()) {
            ChallengeWrapper next = it.next();
            if (next.getType() == type) {
                arrayList3.add(next);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ChallengeWrapper) it2.next()).getChallenge());
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.challenge.IChallengeCenter
    public boolean removeChallenge(AVChallenge challenge) {
        boolean z;
        Intrinsics.checkNotNullParameter(challenge, "challenge");
        ArrayList<ChallengeWrapper> arrayList = this.challenges;
        ListIterator<ChallengeWrapper> listIterator = arrayList.listIterator(arrayList.size());
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        while (true) {
            z = false;
            if (!listIterator.hasPrevious()) {
                break;
            }
            ChallengeWrapper challengeWrapperPrevious = listIterator.previous();
            Intrinsics.checkNotNullExpressionValue(challengeWrapperPrevious, "previous(...)");
            ChallengeWrapper challengeWrapper = challengeWrapperPrevious;
            if (Intrinsics.areEqual(challengeWrapper.getChallenge(), challenge)) {
                if (((Number) MapsKt__MapsKt.getValue(this.counter, challengeWrapper)).intValue() == 1) {
                    this.counter.remove(challengeWrapper);
                    z = true;
                } else {
                    HashMap<ChallengeWrapper, Integer> map = this.counter;
                    map.put(challengeWrapper, Integer.valueOf(((Number) MapsKt__MapsKt.getValue(map, challengeWrapper)).intValue() - 1));
                }
                listIterator.remove();
            }
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.challenge.IChallengeCenter
    public List<AVChallenge> getChallenges(IChallengeCenter.Status status) {
        if (status == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList<ChallengeWrapper> arrayList2 = this.challenges;
        ArrayList arrayList3 = new ArrayList();
        Iterator<ChallengeWrapper> it = arrayList2.iterator();
        while (it.hasNext()) {
            ChallengeWrapper next = it.next();
            if (next.getStatus() == status) {
                arrayList3.add(next);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            arrayList.add(((ChallengeWrapper) it2.next()).getChallenge());
        }
        return arrayList;
    }

    public void removeChallenge(IChallengeCenter.Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ListIterator<ChallengeWrapper> listIterator = this.challenges.listIterator();
        Intrinsics.checkNotNullExpressionValue(listIterator, "listIterator(...)");
        while (listIterator.hasNext()) {
            ChallengeWrapper next = listIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            ChallengeWrapper challengeWrapper = next;
            if (challengeWrapper.getType() == type) {
                if (((Number) MapsKt__MapsKt.getValue(this.counter, challengeWrapper)).intValue() == 1) {
                    this.counter.remove(challengeWrapper);
                } else {
                    HashMap<ChallengeWrapper, Integer> map = this.counter;
                    map.put(challengeWrapper, Integer.valueOf(((Number) MapsKt__MapsKt.getValue(map, challengeWrapper)).intValue() - 1));
                }
                listIterator.remove();
            }
        }
    }

    public ChallengeCenter(ArrayList<ChallengeWrapper> challenges, HashMap<ChallengeWrapper, Integer> counter) {
        Intrinsics.checkNotNullParameter(challenges, "challenges");
        Intrinsics.checkNotNullParameter(counter, "counter");
        this.challenges = challenges;
        this.counter = counter;
    }

    public ArrayList<AVChallenge> getChallenges(IChallengeCenter.Type type, IChallengeCenter.Status status) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<AVChallenge> challenges = getChallenges(status);
        ArrayList<AVChallenge> arrayList = new ArrayList<>();
        ArrayList<ChallengeWrapper> arrayList2 = this.challenges;
        ArrayList arrayList3 = new ArrayList();
        Iterator<ChallengeWrapper> it = arrayList2.iterator();
        while (it.hasNext()) {
            ChallengeWrapper next = it.next();
            if (next.getType() == type) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!challenges.contains(((ChallengeWrapper) next2).getChallenge())) {
                arrayList4.add(next2);
            }
        }
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList.add(((ChallengeWrapper) it3.next()).getChallenge());
        }
        return arrayList;
    }

    public ArrayList<AVChallenge> getChallenges(IChallengeCenter.Status status, IChallengeCenter.Status status2) {
        if (status == null) {
            return new ArrayList<>();
        }
        List<AVChallenge> challenges = getChallenges(status2);
        ArrayList<AVChallenge> arrayList = new ArrayList<>();
        ArrayList<ChallengeWrapper> arrayList2 = this.challenges;
        ArrayList arrayList3 = new ArrayList();
        Iterator<ChallengeWrapper> it = arrayList2.iterator();
        while (it.hasNext()) {
            ChallengeWrapper next = it.next();
            if (next.getStatus() == status) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            if (!challenges.contains(((ChallengeWrapper) next2).getChallenge())) {
                arrayList4.add(next2);
            }
        }
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            arrayList.add(((ChallengeWrapper) it3.next()).getChallenge());
        }
        return arrayList;
    }

    public void offerChallenge(IChallengeCenter.Type type, IChallengeCenter.Status status, AVChallenge aVChallenge) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        if (aVChallenge != null) {
            ChallengeWrapper challengeWrapper = new ChallengeWrapper(type, status, aVChallenge);
            this.challenges.add(challengeWrapper);
            HashMap<ChallengeWrapper, Integer> map = this.counter;
            int iIntValue = 1;
            if (map.containsKey(challengeWrapper)) {
                iIntValue = 1 + ((Number) MapsKt__MapsKt.getValue(this.counter, challengeWrapper)).intValue();
            }
            map.put(challengeWrapper, Integer.valueOf(iIntValue));
        }
    }

    public void offerChallenges(IChallengeCenter.Type type, IChallengeCenter.Status status, List<? extends AVChallenge> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                offerChallenge(type, status, (AVChallenge) it.next());
            }
        }
    }
}
