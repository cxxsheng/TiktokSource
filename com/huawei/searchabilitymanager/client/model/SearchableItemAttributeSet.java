package com.huawei.searchabilitymanager.client.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.huawei.nb.searchmanager.client.model.IndexData;
import com.huawei.nb.searchmanager.client.model.IndexForm;
import com.huawei.nb.searchmanager.utils.logger.DSLog;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* loaded from: classes3.dex */
public class SearchableItemAttributeSet extends IndexData {
    public String CSActionIdentifier;
    public String action;
    public String actionIdentifiers;
    public String activityKeywords;
    public String activityTitle;
    public String activityType;
    public String additionalRecipients;
    public String album;
    public String alternateNames;
    public int appType;
    public String artist;
    public String authors;
    public String category;
    public String city;
    public String comment;
    public String completionDate;
    public String componentName;
    public String contentDescription;
    public float contentRating;
    public String contentType;
    public String contentURL;
    public String country;
    public String creator;
    public String darkThumbnailURL;
    public String dataMimeType;
    public String dataURI;
    public String description;
    public String displayName;
    public String downloadedDate;
    public String dueDate;
    public long duration;
    public String endDate;
    public String expirationDate;
    public long fileSize;
    public String genre;
    public String gpsAreaInformation;
    public String groupId;
    public String hiddenAdditionalRecipients;
    public String identifier;
    public String importantDates;
    public int isAddedtoChart;
    public int isAddedtoCollection;
    public int isBrowsed;
    public int isEligibleForHandoff;
    public int isEligibleForPublicIndexing;
    public int isPriceDrop;
    public int isUserActivity;
    public String keyWords;
    public String kind;
    public String lastUsedDate;
    public float latitude;
    public int likelyJunk;
    public int local;
    public String logoURL;
    public float longitude;
    public String lyricist;
    public String metadataModificationDate;
    public String musicalGenre;
    public String namedLocation;
    public String orderDeliverDetails;
    public int orderStatus;
    public String originalSource;
    public String path;
    public String performers;
    public String persistentIdentifier;
    public String phoneNumber;
    public String phoneNumbers;
    public float pixelHeight;
    public float pixelWidth;
    public String pkgName;
    public long playCount;
    public String primaryRecipients;
    public String producer;
    public float productPrice;
    public float productRating;
    public float rankingHint;
    public int rankingTag;
    public float rating;
    public String ratingDescription;
    public int saleNumber;
    public SimpleDateFormat smFormat = new SimpleDateFormat("yyyy.MM.dd");
    public String startDate;
    public String stateOrProvince;
    public int storeStatus;
    public String subThoroughfare;
    public String subject;
    public int supportsNavigation;
    public int supportsPhoneCall;
    public String tag;
    public String textContent;
    public String theme;
    public String thoroughfare;
    public String thumbnailURL;
    public String title;
    public String uniqueIdentifier;
    public String url;
    public long userCreated;
    public String webPageUrl;

    public String getAction() {
        return super.getAsString("action");
    }

    public String getActionIdentifiers() {
        return super.getAsString("actionIdentifiers");
    }

    public String getActivityKeywords() {
        return super.getAsString("activityKeywords");
    }

    public String getActivityTitle() {
        return super.getAsString("activityTitle");
    }

    public String getActivityType() {
        return super.getAsString("activityType");
    }

    public String getAdditionalRecipients() {
        return super.getAsString("additionalRecipients");
    }

    public String getAlbum() {
        return super.getAsString("album");
    }

    public String getAlternateNames() {
        return super.getAsString("alternateNames");
    }

    public String getArtist() {
        return super.getAsString("artist");
    }

    public String getAuthors() {
        return super.getAsString("authors");
    }

    public String getCSActionIdentifier() {
        return super.getAsString("CSActionIdentifier");
    }

    public String getCategory() {
        return super.getAsString("category");
    }

    public String getCity() {
        return super.getAsString("city");
    }

    public String getComment() {
        return super.getAsString(UGCMonitor.EVENT_COMMENT);
    }

    public String getCompletionDate() {
        return super.getAsString("completionDate");
    }

    public String getComponentName() {
        return super.getAsString("componentName");
    }

    public String getContentDescription() {
        return super.getAsString("contentDescription ");
    }

    public String getContentType() {
        return super.getAsString("contentType");
    }

    public String getContentURL() {
        return super.getAsString("contentURL");
    }

    public String getCountry() {
        return super.getAsString("country");
    }

    public String getCreator() {
        return super.getAsString(AttributeSet.CREATOR);
    }

    public String getDarkThumbnailURL() {
        return super.getAsString("darkThumbnailURL");
    }

    public String getDataMimeType() {
        return super.getAsString("dataMimeType");
    }

    public String getDataURI() {
        return super.getAsString("dataURI");
    }

    public String getDescription() {
        return super.getAsString(MiPushMessage.KEY_DESC);
    }

    public String getDisplayName() {
        return super.getAsString("displayName");
    }

    public String getDownloadedDate() {
        return super.getAsString("downloadedDate");
    }

    public String getDueDate() {
        return super.getAsString("dueDate");
    }

    public String getEndDate() {
        return super.getAsString("endDate");
    }

    public String getExpirationDate() {
        return super.getAsString("expirationDate");
    }

    public String getGenre() {
        return super.getAsString("genre");
    }

    public String getGpsAreaInformation() {
        return super.getAsString("gpsAreaInformation");
    }

    public String getGroupId() {
        return super.getAsString("groupId");
    }

    public String getHiddenAdditionalRecipients() {
        return super.getAsString("hiddenAdditionalRecipients");
    }

    public String getIdentifier() {
        return super.getAsString("identifier");
    }

    public String getImportantDates() {
        return super.getAsString("importantDates");
    }

    public String getKeyWords() {
        return super.getAsString("keyWords");
    }

    public String getKind() {
        return super.getAsString("kind");
    }

    public String getLastUsedDate() {
        return super.getAsString("lastUsedDate");
    }

    public String getLogoURL() {
        return super.getAsString("logoURL");
    }

    public String getLyricist() {
        return super.getAsString("lyricist");
    }

    public String getMetadataModificationDate() {
        return super.getAsString("metadataModificationDate");
    }

    public String getMusicalGenre() {
        return super.getAsString("musicalGenre");
    }

    public String getNamedLocation() {
        return super.getAsString("namedLocation");
    }

    public String getOrderDeliverDetails() {
        return super.getAsString("orderDeliverDetails");
    }

    public String getOriginalSource() {
        return super.getAsString("originalSource");
    }

    public String getPath() {
        return super.getAsString(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
    }

    public String getPerformers() {
        return super.getAsString("performers");
    }

    public String getPersistentIdentifier() {
        return super.getAsString("persistentIdentifier");
    }

    public String getPhoneNumber() {
        return super.getAsString("phoneNumber");
    }

    public String getPhoneNumbers() {
        return super.getAsString("phoneNumbers");
    }

    public String getPrimaryRecipients() {
        return super.getAsString("primaryRecipients");
    }

    public String getProducer() {
        return super.getAsString("producer");
    }

    public String getRatingDescription() {
        return super.getAsString("ratingDescription");
    }

    public String getStartDate() {
        return super.getAsString("startDate");
    }

    public String getStateOrProvince() {
        return super.getAsString("stateOrProvince");
    }

    public String getSubThoroughfare() {
        return super.getAsString("subThoroughfare");
    }

    public String getSubject() {
        return super.getAsString("subject");
    }

    public String getTag() {
        return super.getAsString("tag");
    }

    public String getTextContent() {
        return super.getAsString("textContent");
    }

    public String getTheme() {
        return super.getAsString("theme");
    }

    public String getThoroughfare() {
        return super.getAsString("thoroughfare");
    }

    public String getThumbnailURL() {
        return super.getAsString("thumbnailURL");
    }

    public String getTitle() {
        return super.getAsString(MiPushMessage.KEY_TITLE);
    }

    public String getUniqueIdentifier() {
        return super.getAsString("uniqueIdentifier");
    }

    public String getUrl() {
        return super.getAsString("url");
    }

    public String getWebPageUrl() {
        return super.getAsString("webPageUrl");
    }

    public int getAppType() {
        return super.getAsInteger("appType").intValue();
    }

    public float getContentRating() {
        return super.getAsFloat("contentRating").floatValue();
    }

    public long getDuration() {
        return super.getAsLong("duration").longValue();
    }

    public long getFileSize() {
        return super.getAsLong("fileSize").longValue();
    }

    public int getIsAddedtoChart() {
        return super.getAsInteger("isAddedtoChart").intValue();
    }

    public int getIsAddedtoCollection() {
        return super.getAsInteger("isAddedtoCollection").intValue();
    }

    public int getIsBrowsed() {
        return super.getAsInteger("isBrowsed").intValue();
    }

    public int getIsEligibleForHandoff() {
        return super.getAsInteger("isEligibleForHandoff").intValue();
    }

    public int getIsEligibleForPublicIndexing() {
        return super.getAsInteger("isEligibleForPublicIndexing").intValue();
    }

    public int getIsPriceDrop() {
        return super.getAsInteger("isPriceDrop").intValue();
    }

    public int getIsUserActivity() {
        return super.getAsInteger("isUserActivity").intValue();
    }

    public float getLatitude() {
        return super.getAsFloat("latitude").floatValue();
    }

    public int getLikelyJunk() {
        return super.getAsInteger("likelyJunk").intValue();
    }

    public int getLocal() {
        return super.getAsInteger("local").intValue();
    }

    public float getLongitude() {
        return super.getAsFloat("longitude").floatValue();
    }

    public int getOrderStatus() {
        return super.getAsInteger("orderStatus").intValue();
    }

    public float getPixelHeight() {
        return super.getAsFloat("pixelHeight").floatValue();
    }

    public float getPixelWidth() {
        return super.getAsFloat("pixelWidth").floatValue();
    }

    public long getPlayCount() {
        return super.getAsLong("playCount").longValue();
    }

    public float getProductPrice() {
        return super.getAsFloat("productPrice").floatValue();
    }

    public float getProductRating() {
        return super.getAsFloat("productRating").floatValue();
    }

    public float getRankingHint() {
        return super.getAsFloat("rankingHint").floatValue();
    }

    public int getRankingTag() {
        return super.getAsInteger("rankingTag").intValue();
    }

    public float getRating() {
        return super.getAsFloat("rating").floatValue();
    }

    public int getSaleNumber() {
        return super.getAsInteger("saleNumber").intValue();
    }

    public int getStoreStatus() {
        return super.getAsInteger("storeStatus").intValue();
    }

    public int getSupportsNavigation() {
        return super.getAsInteger("supportsNavigation").intValue();
    }

    public int getSupportsPhoneCall() {
        return super.getAsInteger("supportsPhoneCall").intValue();
    }

    public long getUserCreated() {
        return super.getAsLong("userCreated").longValue();
    }

    public static List<IndexForm> getCommonIndexForm() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IndexForm("pkgName", "sorted", false, true, false));
        arrayList.add(new IndexForm("uniqueIdentifier", "noAnalyzed", true, true, false));
        arrayList.add(new IndexForm("contentType", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("displayName", "analyzed", false, true, false));
        arrayList.add(new IndexForm(MiPushMessage.KEY_DESC, "analyzed", false, true, false));
        arrayList.add(new IndexForm("alternateNames", "analyzed", false, true, true));
        arrayList.add(new IndexForm("contentURL", "no", false, true, false));
        arrayList.add(new IndexForm(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm(MiPushMessage.KEY_TITLE, "analyzed", false, true, true));
        arrayList.add(new IndexForm("metadataModificationDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("keyWords", "analyzed", false, true, true));
        arrayList.add(new IndexForm("darkThumbnailURL", "no", false, true, false));
        arrayList.add(new IndexForm("thumbnailURL", "no", false, true, false));
        arrayList.add(new IndexForm("logoURL", "no", false, true, false));
        arrayList.add(new IndexForm("rankingHint", "float", false, true, false));
        arrayList.add(new IndexForm("groupId", "sorted", false, true, false));
        arrayList.add(new IndexForm("userCreated", "long", false, true, true));
        arrayList.add(new IndexForm("identifier", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("contentDescription ", "analyzed", false, true, true));
        arrayList.add(new IndexForm(AttributeSet.CREATOR, "analyzed", false, true, false));
        arrayList.add(new IndexForm("fileSize", "long", false, true, false));
        arrayList.add(new IndexForm("kind", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("subject", "analyzed", false, true, true));
        arrayList.add(new IndexForm("theme", "analyzed", false, true, true));
        arrayList.add(new IndexForm("downloadedDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("lastUsedDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("duration", "long", false, true, false));
        arrayList.add(new IndexForm("contentRating", "float", false, true, false));
        arrayList.add(new IndexForm("local", "integer", false, true, false));
        arrayList.add(new IndexForm("originalSource", "analyzed", false, true, false));
        arrayList.add(new IndexForm("performers", "noAnalyzed", false, true, true));
        arrayList.add(new IndexForm("playCount", "long", false, true, false));
        arrayList.add(new IndexForm("producer", "analyzed", false, true, true));
        arrayList.add(new IndexForm("rating", "float", false, true, false));
        arrayList.add(new IndexForm("ratingDescription", "analyzed", false, true, true));
        arrayList.add(new IndexForm("url", "no", false, true, false));
        arrayList.add(new IndexForm(UGCMonitor.EVENT_COMMENT, "analyzed", false, true, true));
        arrayList.add(new IndexForm("genre", "analyzed", false, true, true));
        arrayList.add(new IndexForm("album", "analyzed", false, true, true));
        arrayList.add(new IndexForm("artist", "analyzed", false, true, true));
        arrayList.add(new IndexForm("lyricist", "analyzed", false, true, true));
        arrayList.add(new IndexForm("musicalGenre", "analyzed", false, true, true));
        arrayList.add(new IndexForm("actionIdentifiers", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("supportsNavigation", "integer", false, true, false));
        arrayList.add(new IndexForm("supportsPhoneCall", "integer", false, true, false));
        arrayList.add(new IndexForm("CSActionIdentifier", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("phoneNumber", "noAnalyzed", false, true, true));
        arrayList.add(new IndexForm("primaryRecipients", "noAnalyzed", false, true, true));
        arrayList.add(new IndexForm("additionalRecipients", "noAnalyzed", false, true, true));
        arrayList.add(new IndexForm("hiddenAdditionalRecipients", "noAnalyzed", false, true, true));
        arrayList.add(new IndexForm("authors", "noAnalyzed", false, true, true));
        arrayList.add(new IndexForm("textContent", "analyzed", false, true, true));
        arrayList.add(new IndexForm("likelyJunk", "integer", false, true, false));
        arrayList.add(new IndexForm("gpsAreaInformation", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("city", "analyzed", false, true, true));
        arrayList.add(new IndexForm("country", "analyzed", false, true, true));
        arrayList.add(new IndexForm("stateOrProvince", "analyzed", false, true, true));
        arrayList.add(new IndexForm("namedLocation", "analyzed", false, true, true));
        arrayList.add(new IndexForm("subThoroughfare", "analyzed", false, true, true));
        arrayList.add(new IndexForm("thoroughfare", "analyzed", false, true, true));
        arrayList.add(new IndexForm("latitude", "float", false, true, false));
        arrayList.add(new IndexForm("longitude", "float", false, true, false));
        arrayList.add(new IndexForm("pixelHeight", "float", false, true, false));
        arrayList.add(new IndexForm("pixelWidth", "float", false, true, false));
        arrayList.add(new IndexForm("tag", "analyzed", false, true, true));
        arrayList.add(new IndexForm("phoneNumbers", "analyzed", false, true, true));
        arrayList.add(new IndexForm("completionDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("dueDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("endDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("importantDates", "no", false, true, false));
        arrayList.add(new IndexForm("startDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("isUserActivity", "integer", false, true, false));
        arrayList.add(new IndexForm("activityType", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("persistentIdentifier", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("activityTitle", "analyzed", false, true, true));
        arrayList.add(new IndexForm("activityKeywords", "analyzed", false, true, true));
        arrayList.add(new IndexForm("isEligibleForPublicIndexing", "no", false, true, false));
        arrayList.add(new IndexForm("isEligibleForHandoff", "no", false, true, false));
        arrayList.add(new IndexForm("componentName", "no", false, true, false));
        arrayList.add(new IndexForm("action", "no", false, true, false));
        arrayList.add(new IndexForm("dataURI", "no", false, true, false));
        arrayList.add(new IndexForm("dataMimeType", "no", false, true, false));
        arrayList.add(new IndexForm("webPageUrl", "no", false, true, false));
        arrayList.add(new IndexForm("expirationDate", "sorted", false, true, false));
        arrayList.add(new IndexForm("category", "noAnalyzed", false, true, false));
        arrayList.add(new IndexForm("isBrowsed", "no", false, true, false));
        arrayList.add(new IndexForm("isAddedtoCollection", "no", false, true, false));
        arrayList.add(new IndexForm("isAddedtoChart", "no", false, true, false));
        arrayList.add(new IndexForm("productPrice", "float", false, true, false));
        arrayList.add(new IndexForm("productRating", "float", false, true, false));
        arrayList.add(new IndexForm("saleNumber", "integer", false, true, false));
        arrayList.add(new IndexForm("isPriceDrop", "no", false, true, false));
        arrayList.add(new IndexForm("storeStatus", "integer", false, true, false));
        arrayList.add(new IndexForm("orderStatus", "integer", false, true, false));
        arrayList.add(new IndexForm("orderDeliverDetails", "analyzed", false, true, false));
        arrayList.add(new IndexForm("rankingTag", "integer", false, true, false));
        arrayList.add(new IndexForm("appType", "integer", false, true, false));
        return arrayList;
    }

    public void setAction(String str) {
        this.action = str;
        super.put("action", str);
    }

    public void setActionIdentifiers(String str) {
        this.actionIdentifiers = str;
        super.put("actionIdentifiers", str);
    }

    public void setActivityTitle(String str) {
        this.activityTitle = str;
        super.put("activityTitle", str);
    }

    public void setActivityType(String str) {
        this.activityType = str;
        super.put("activityType", str);
    }

    public void setAdditionalRecipients(String str) {
        this.additionalRecipients = str;
        super.put("additionalRecipients", str);
    }

    public void setAlbum(String str) {
        this.album = str;
        super.put("album", str);
    }

    public void setArtist(String str) {
        this.artist = str;
        super.put("artist", str);
    }

    public void setAuthors(String str) {
        this.authors = str;
        super.put("authors", str);
    }

    public void setCSActionIdentifier(String str) {
        this.CSActionIdentifier = str;
        super.put("CSActionIdentifier", str);
    }

    public void setCategory(String str) {
        this.category = str;
        super.put("category", str);
    }

    public void setCity(String str) {
        this.city = str;
        super.put("city", str);
    }

    public void setComment(String str) {
        this.comment = str;
        super.put(UGCMonitor.EVENT_COMMENT, str);
    }

    public void setComponentName(String str) {
        this.componentName = str;
        super.put("componentName", str);
    }

    public void setContentDescription(String str) {
        this.contentDescription = str;
        super.put("contentDescription ", str);
    }

    public void setContentType(String str) {
        this.contentType = str;
        super.put("contentType", str);
    }

    public void setCountry(String str) {
        this.country = str;
        super.put("country", str);
    }

    public void setCreator(String str) {
        this.creator = str;
        super.put(AttributeSet.CREATOR, str);
    }

    public void setDarkThumbnailURL(String str) {
        this.darkThumbnailURL = str;
        super.put("darkThumbnailURL", str);
    }

    public void setDataMimeType(String str) {
        this.dataMimeType = str;
        super.put("dataMimeType", str);
    }

    public void setDataURI(String str) {
        this.dataURI = str;
        super.put("dataURI", str);
    }

    public void setDescription(String str) {
        this.description = str;
        super.put(MiPushMessage.KEY_DESC, str);
    }

    public void setDisplayName(String str) {
        this.displayName = str;
        super.put("displayName", str);
    }

    public void setGenre(String str) {
        this.genre = str;
        super.put("genre", str);
    }

    public void setGpsAreaInformation(String str) {
        this.gpsAreaInformation = str;
        super.put("gpsAreaInformation", str);
    }

    public void setGroupId(String str) {
        this.groupId = str;
        super.put("groupId", str);
    }

    public void setHiddenAdditionalRecipients(String str) {
        this.hiddenAdditionalRecipients = str;
        super.put("hiddenAdditionalRecipients", str);
    }

    public void setIdentifier(String str) {
        this.identifier = str;
        super.put("identifier", str);
    }

    public void setKind(String str) {
        this.kind = str;
        super.put("kind", str);
    }

    public void setLogoURL(String str) {
        this.logoURL = str;
        super.put("logoURL", str);
    }

    public void setLyricist(String str) {
        this.lyricist = str;
        super.put("lyricist", str);
    }

    public void setMusicalGenre(String str) {
        this.musicalGenre = str;
        super.put("musicalGenre", str);
    }

    public void setNamedLocation(String str) {
        this.namedLocation = str;
        super.put("namedLocation", str);
    }

    private void setPkgName(String str) {
        this.pkgName = str;
        super.put("pkgName", str);
    }

    public void setAppType(int i) {
        this.appType = i;
        super.put("appType", Integer.valueOf(i));
    }

    public void setCompletionDate(Date date) {
        String str = this.smFormat.format(date);
        this.completionDate = str;
        super.put("completionDate", str);
    }

    public void setContentRating(float f) {
        this.contentRating = f;
        super.put("contentRating", Float.valueOf(f));
    }

    public void setContentURL(URL url) {
        String string = url.toString();
        this.contentURL = string;
        super.put("contentURL", string);
    }

    public void setDownloadedDate(Date date) {
        String str = this.smFormat.format(this.metadataModificationDate);
        this.downloadedDate = str;
        super.put("downloadedDate", str);
    }

    public void setDueDate(Date date) {
        String str = this.smFormat.format(date);
        this.dueDate = str;
        super.put("dueDate", str);
    }

    public void setDuration(long j) {
        this.duration = j;
        super.put("duration", Long.valueOf(j));
    }

    public void setEndDate(Date date) {
        String str = this.smFormat.format(date);
        this.endDate = str;
        super.put("endDate", str);
    }

    public void setFileSize(long j) {
        this.fileSize = j;
        super.put("fileSize", Long.valueOf(j));
    }

    public void setIsAddedtoChart(boolean z) {
        this.isAddedtoChart = z ? 1 : 0;
        super.put("isAddedtoChart", Integer.valueOf(z ? 1 : 0));
    }

    public void setIsAddedtoCollection(boolean z) {
        this.isAddedtoCollection = z ? 1 : 0;
        super.put("isAddedtoCollection", Integer.valueOf(z ? 1 : 0));
    }

    public void setIsBrowsed(boolean z) {
        this.isBrowsed = z ? 1 : 0;
        super.put("isBrowsed", Integer.valueOf(z ? 1 : 0));
    }

    public void setIsEligibleForHandoff(boolean z) {
        this.isEligibleForHandoff = z ? 1 : 0;
        super.put("isEligibleForHandoff", Integer.valueOf(z ? 1 : 0));
    }

    public void setIsEligibleForPublicIndexing(boolean z) {
        this.isEligibleForPublicIndexing = z ? 1 : 0;
        super.put("isEligibleForPublicIndexing", Integer.valueOf(z ? 1 : 0));
    }

    public void setIsPriceDrop(boolean z) {
        this.isPriceDrop = z ? 1 : 0;
        super.put("isPriceDrop", Integer.valueOf(z ? 1 : 0));
    }

    public void setIsUserActivity(int i) {
        this.isUserActivity = i;
        super.put("isUserActivity", Integer.valueOf(i));
    }

    public void setLastUsedDate(Date date) {
        String str = this.smFormat.format(date);
        this.lastUsedDate = str;
        super.put("lastUsedDate", str);
    }

    public void setLatitude(float f) {
        this.latitude = f;
        super.put("latitude", Float.valueOf(f));
    }

    public void setLikelyJunk(int i) {
        this.likelyJunk = i;
        super.put("likelyJunk", Integer.valueOf(i));
    }

    public void setLocal(int i) {
        this.local = i;
        super.put("local", Integer.valueOf(i));
    }

    public void setLongitude(float f) {
        this.longitude = f;
        super.put("longitude", Float.valueOf(f));
    }

    public void setMetadataModificationDate(Date date) {
        String str = this.smFormat.format(date);
        this.metadataModificationDate = str;
        super.put("metadataModificationDate", str);
    }

    public void setOrderDeliverDetails(String str) {
        this.orderDeliverDetails = str;
        super.put("orderDeliverDetails", str);
    }

    public void setOrderStatus(int i) {
        this.orderStatus = i;
        super.put("orderStatus", Integer.valueOf(i));
    }

    public void setOriginalSource(String str) {
        this.originalSource = str;
        super.put("originalSource", str);
    }

    public void setPath(String str) {
        this.path = str;
        super.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
    }

    public void setPersistentIdentifier(String str) {
        this.persistentIdentifier = str;
        super.put("persistentIdentifier", str);
    }

    public void setPhoneNumber(String str) {
        this.phoneNumber = str;
        super.put("phoneNumber", str);
    }

    public void setPixelHeight(float f) {
        this.pixelHeight = f;
        super.put("pixelHeight", Float.valueOf(f));
    }

    public void setPixelWidth(float f) {
        this.pixelWidth = f;
        super.put("pixelWidth", Float.valueOf(f));
    }

    public void setPlayCount(long j) {
        this.playCount = j;
        super.put("playCount", Long.valueOf(j));
    }

    public void setPrimaryRecipients(String str) {
        this.primaryRecipients = str;
        super.put("primaryRecipients", str);
    }

    public void setProducer(String str) {
        this.producer = str;
        super.put("producer", str);
    }

    public void setProductPrice(float f) {
        this.productPrice = f;
        super.put("productPrice", Float.valueOf(f));
    }

    public void setProductRating(float f) {
        this.productRating = f;
        super.put("productRating", Float.valueOf(f));
    }

    public void setRankingHint(float f) {
        this.rankingHint = f;
        super.put("rankingHint", Float.valueOf(f));
    }

    public void setRankingTag(boolean z) {
        this.rankingTag = z ? 1 : 0;
        super.put("rankingTag", Integer.valueOf(z ? 1 : 0));
    }

    public void setRating(float f) {
        this.rating = f;
        super.put("rating", Float.valueOf(f));
    }

    public void setRatingDescription(String str) {
        this.ratingDescription = str;
        super.put("ratingDescription", str);
    }

    public void setSaleNumber(int i) {
        this.saleNumber = i;
        super.put("saleNumber", Integer.valueOf(i));
    }

    public void setStartDate(Date date) {
        String str = this.smFormat.format(date);
        this.startDate = str;
        super.put("startDate", str);
    }

    public void setStateOrProvince(String str) {
        this.stateOrProvince = str;
        super.put("stateOrProvince", str);
    }

    public void setStoreStatus(int i) {
        this.storeStatus = i;
        super.put("storeStatus", Integer.valueOf(i));
    }

    public void setSubThoroughfare(String str) {
        this.subThoroughfare = str;
        super.put("subThoroughfare", str);
    }

    public void setSubject(String str) {
        this.subject = str;
        super.put("subject", str);
    }

    public void setSupportsNavigation(int i) {
        this.supportsNavigation = i;
        super.put("supportsNavigation", Integer.valueOf(i));
    }

    public void setSupportsPhoneCall(int i) {
        this.supportsPhoneCall = i;
        super.put("supportsPhoneCall", Integer.valueOf(i));
    }

    public void setTextContent(String str) {
        this.textContent = str;
        super.put("textContent", str);
    }

    public void setTheme(String str) {
        this.theme = str;
        super.put("theme", str);
    }

    public void setThoroughfare(String str) {
        this.thoroughfare = str;
        super.put("thoroughfare", str);
    }

    public void setThumbnailURL(String str) {
        this.thumbnailURL = str;
        super.put("thumbnailURL", str);
    }

    public void setTitle(String str) {
        this.title = str;
        super.put(MiPushMessage.KEY_TITLE, str);
    }

    public void setUniqueIdentifier(String str) {
        this.uniqueIdentifier = str;
        super.put("uniqueIdentifier", str);
    }

    public void setUrl(URL url) {
        String string = url.toString();
        this.url = string;
        super.put("url", string);
    }

    public void setUserCreated(long j) {
        this.userCreated = j;
        super.put("userCreated", Long.valueOf(j));
    }

    public void setWebPageUrl(String str) {
        this.webPageUrl = str;
        super.put("webPageUrl", str);
    }

    public void setActivityKeywords(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        this.activityKeywords = string;
        super.put("activityKeywords", string);
    }

    public void setAlternateNames(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        this.alternateNames = string;
        super.put("alternateNames", string);
    }

    public void setExpirationDate(Date date) {
        if (date.compareTo(new Date()) <= 0) {
            DSLog.et("SearchableItemAttributeSet", "the expirationDate cannot less than currentTime.", new Object[0]);
            return;
        }
        String str = this.smFormat.format(date);
        this.expirationDate = str;
        super.put("expirationDate", str);
    }

    public void setImportantDates(Date[] dateArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (Date date : dateArr) {
            String str = this.smFormat.format(date);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        this.importantDates = string;
        super.put("importantDates", string);
    }

    public void setKeyWords(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        this.keyWords = string;
        super.put("keyWords", string);
    }

    public void setPerformers(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        this.performers = string;
        super.put("performers", string);
    }

    public void setPhoneNumbers(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        this.phoneNumbers = string;
        super.put("phoneNumbers", string);
    }

    public void setTag(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (String str : strArr) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            stringBuffer.append(StringBuilderCache.release(sb));
        }
        String string = stringBuffer.toString();
        this.tag = string;
        super.put("tag", string);
    }

    public boolean setCustomValues(Float f, IndexForm indexForm) {
        if (indexForm != null && f != null) {
            super.put(indexForm.getIndexFieldName(), f);
            return true;
        }
        return false;
    }

    public boolean setCustomValues(Double d, IndexForm indexForm) {
        if (indexForm != null && d != null) {
            super.put(indexForm.getIndexFieldName(), d);
            return true;
        }
        return false;
    }

    public boolean setCustomValues(Long l, IndexForm indexForm) {
        if (indexForm != null && l != null) {
            super.put(indexForm.getIndexFieldName(), l);
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SearchableItemAttributeSet(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            r2.<init>()
            java.text.SimpleDateFormat r1 = new java.text.SimpleDateFormat
            java.lang.String r0 = "yyyy.MM.dd"
            r1.<init>(r0)
            r2.smFormat = r1
            r3.getClass()
            int r0 = r3.hashCode()
            java.lang.String r1 = "application"
            switch(r0) {
                case 100313435: goto L24;
                case 951526432: goto L2d;
                case 951530617: goto L36;
                case 954925063: goto L3f;
                case 1554253136: goto L48;
                default: goto L19;
            }
        L19:
            r2.contentType = r1
        L1b:
            java.lang.String r0 = r2.contentType
            r2.setContentType(r0)
            r2.setPkgName(r4)
            return
        L24:
            java.lang.String r0 = "image"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L19
        L2d:
            java.lang.String r0 = "contact"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L19
        L36:
            java.lang.String r0 = "content"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L19
        L3f:
            java.lang.String r0 = "message"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4f
            goto L19
        L48:
            boolean r0 = r3.equals(r1)
            if (r0 != 0) goto L4f
            goto L19
        L4f:
            r2.contentType = r3
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.searchabilitymanager.client.model.SearchableItemAttributeSet.<init>(java.lang.String, java.lang.String):void");
    }

    public boolean setCustomValues(Integer num, IndexForm indexForm) {
        if (indexForm != null && num != null) {
            super.put(indexForm.getIndexFieldName(), num);
            return true;
        }
        return false;
    }

    public boolean setCustomValues(String str, IndexForm indexForm) {
        if (indexForm != null && str != null) {
            super.put(indexForm.getIndexFieldName(), str);
            return true;
        }
        return false;
    }
}
